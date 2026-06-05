package com.dd.visitor.repository;

import java.util.Optional;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import com.dd.visitor.entity.VisitorEntity;

@Repository
public interface VisitorRepository extends JpaRepository<VisitorEntity, Long>, 
                                           JpaSpecificationExecutor<VisitorEntity> {
    
    Optional<VisitorEntity> findByBadgeNumber(String badgeNumber);
    List<VisitorEntity> findByCheckOutTimeIsNullOrderByCheckInTimeDesc();
    
    // Spring Data JPA automatically provides:
    // Page<T> findAll(Specification<T> spec, Pageable pageable);
}