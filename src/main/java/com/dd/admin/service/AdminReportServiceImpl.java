package com.dd.admin.service;

import java.time.LocalDate;
import java.time.LocalTime;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.dd.exception.ResourceNotFoundException;
import com.dd.visitor.dto.VisitorResponseDTO;
import com.dd.visitor.entity.VisitorEntity;
import com.dd.visitor.mapper.VisitorMapper;
import com.dd.visitor.repository.VisitorRepository;
import com.dd.visitor.service.IVisitorBadgeService; // 💡 Reuses your split badge generator engine
import com.dd.visitor.specification.VisitorSpecification;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true) 
public class AdminReportServiceImpl implements IAdminReportService {

    private final VisitorRepository visitorRepository;
    private final VisitorMapper visitorMapper;
    private final IVisitorBadgeService badgeService; 

   //1. Fetch Visitor by Badge Number with Validation and Error Handling
    @Override
    public VisitorResponseDTO getVisitorBadgeByNumber(String badgeNumber) {
        if (badgeNumber == null || badgeNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Badge number query parameter cannot be empty.");
        }

        
        VisitorEntity visitor = visitorRepository.findByBadgeNumber(badgeNumber.trim())
                .orElseThrow(() -> new ResourceNotFoundException(
                    "No active registration found for badge token: " + badgeNumber));

        
        return badgeService.buildBadgeResponse(visitor);
    }

    //2. Dynamic Visitor Report with Advanced Filtering and Pagination
    @Override
    public Page<VisitorResponseDTO> getFilteredVisitorReports(
            String department, String floor, 
            LocalDate startDate, LocalDate endDate, 
            LocalTime startTime, LocalTime endTime, 
            Pageable pageable) {
        
       
        Specification<VisitorEntity> spec = Specification.allOf(VisitorSpecification.fetchHostAndDesignation());

       
        if (department != null && !department.trim().isEmpty()) {
            spec = spec.and(VisitorSpecification.hasDepartment(department));
        }

        if (floor != null && !floor.trim().isEmpty()) {
            spec = spec.and(VisitorSpecification.hasFloor(floor));
        }

       
        if (startDate != null || endDate != null) {
            spec = spec.and(VisitorSpecification.checkedInBetweenDates(startDate, endDate));
        }
        
        if (startTime != null && endTime != null) {
            spec = spec.and(VisitorSpecification.checkedInBetweenTimes(startTime, endTime));
        }

       
        Page<VisitorEntity> entityPage = visitorRepository.findAll(spec, pageable);

       
        return entityPage.map(entity -> visitorMapper.toResponseDTO(entity));
    }
}