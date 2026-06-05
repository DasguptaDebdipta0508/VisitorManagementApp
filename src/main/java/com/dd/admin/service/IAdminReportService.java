package com.dd.admin.service;

import java.time.LocalDate;
import java.time.LocalTime;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.dd.visitor.dto.VisitorResponseDTO;

public interface IAdminReportService {
    
	 //1. RETRIEVE VISITOR DETAILS FOR A GIVEN BADGE NUMBER (For display on the frontend)
    VisitorResponseDTO getVisitorBadgeByNumber(String badgeNumber);
    
    // 2. FILTERED REPORTING WITH PAGINATION (Department, Floor, Date Range, Time Range)
    Page<VisitorResponseDTO> getFilteredVisitorReports(
            String department, String floor, 
            LocalDate startDate, LocalDate endDate, 
            LocalTime startTime, LocalTime endTime, 
            Pageable pageable);
}