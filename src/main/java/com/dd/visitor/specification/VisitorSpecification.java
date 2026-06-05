package com.dd.visitor.specification;

import java.time.LocalDate;
import java.time.LocalTime;
import org.springframework.data.jpa.domain.Specification;
import com.dd.visitor.entity.VisitorEntity;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;

public class VisitorSpecification {

    // 🌟 FIXED: Join Fetch with Pagination Safety (Distinct)
    public static Specification<VisitorEntity> fetchHostAndDesignation() {
        return (root, query, cb) -> {
            if (Long.class != query.getResultType()) {
                root.fetch("hostEmployee", JoinType.INNER);
                query.distinct(true); 
            }
            return cb.conjunction();
        };
    }

    // 1. Filter by Host Employee's Department
    public static Specification<VisitorEntity> hasDepartment(String department) {
        return (root, query, cb) -> {
            if (department == null || department.trim().isEmpty()) return null;
            Join<Object, Object> hostEmployee = root.join("hostEmployee");
            return cb.equal(hostEmployee.get("department"), department.trim());
        };
    }

    // 2. FIXED: Type-Safe Floor Comparison (String to Integer)
    public static Specification<VisitorEntity> hasFloor(String floor) {
        return (root, query, cb) -> {
            if (floor == null || floor.trim().isEmpty()) return null;
            try {
                int floorNumber = Integer.parseInt(floor.trim());
                Join<Object, Object> hostEmployee = root.join("hostEmployee");
                return cb.equal(hostEmployee.get("floor"), floorNumber);
            } catch (NumberFormatException e) {
                return cb.disjunction(); 
            }
        };
    }

    // 3. Filter by Check-In Date Range
    public static Specification<VisitorEntity> checkedInBetweenDates(LocalDate startDate, LocalDate endDate) {
        return (root, query, cb) -> {
            if (startDate == null && endDate == null) return null;
            if (endDate == null) return cb.greaterThanOrEqualTo(root.get("checkInTime"), startDate.atStartOfDay());
            if (startDate == null) return cb.lessThanOrEqualTo(root.get("checkInTime"), endDate.atTime(23, 59, 59));
            return cb.between(root.get("checkInTime"), startDate.atStartOfDay(), endDate.atTime(23, 59, 59));
        };
    }

    // 4. FIXED: Production-Safe Time Filtering using DB Function
    public static Specification<VisitorEntity> checkedInBetweenTimes(LocalTime startTime, LocalTime endTime) {
        return (root, query, cb) -> {
            if (startTime == null || endTime == null) return null;
            
            // "TIME" is the standard SQL function for most relational DBs
            return cb.between(
                cb.function("TIME", LocalTime.class, root.get("checkInTime")), 
                startTime, 
                endTime
            );
        };
    }
}