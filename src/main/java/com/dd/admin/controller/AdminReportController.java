package com.dd.admin.controller;

import java.time.LocalDate;
import java.time.LocalTime;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.dd.admin.service.IAdminReportService;
import com.dd.visitor.dto.VisitorResponseDTO;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/v1/api/admin")
@RequiredArgsConstructor
@Tag(name = "Admin Reports", description = "Administrative analytics, audit logs, and badge management tools")
public class AdminReportController {

    private final IAdminReportService adminReportService;

    //1. GUI Endpoint for advanced log filtering and grid generation
    @GetMapping("/reports")
    @Operation(summary = "Get filtered visitor logs", 
    description = "Fetch paginated visitor logs with support for multi-criteria filtering (Department, Floor, Date/Time).")
    @ApiResponses({
		@ApiResponse(responseCode = "200", description = "Logs retrieved successfully"),
		@ApiResponse(responseCode = "400", description = "Invalid date/time format provided"),
		@ApiResponse(responseCode = "401", description = "Unauthorized access")
	})
    public ResponseEntity<Page<VisitorResponseDTO>> getMasterLogs(
            @RequestParam(required = false) String department,
            @RequestParam(required = false) String floor,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.TIME) LocalTime startTime,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.TIME) LocalTime endTime,
            Pageable pageable) {
            
        Page<VisitorResponseDTO> reports = adminReportService.getFilteredVisitorReports(
                department, floor, startDate, endDate, startTime, endTime, pageable);
        return ResponseEntity.ok(reports);
    }

    //2. GUI Endpoint to display active details to reprint missing cards
    @GetMapping("/badge/{badgeNumber}")
    @Operation(summary = "Reprint badge details", 
    description = "Retrieves active visitor data to reprint a lost or damaged badge.")
	@ApiResponses({
		@ApiResponse(responseCode = "200", description = "Badge details found"),
		@ApiResponse(responseCode = "404", description = "Badge number not found in active records"),
		@ApiResponse(responseCode = "401", description = "Unauthorized access")
	})
    public ResponseEntity<VisitorResponseDTO> reprintBadge(@PathVariable String badgeNumber) {
        VisitorResponseDTO badgeDetails = adminReportService.getVisitorBadgeByNumber(badgeNumber);
        return ResponseEntity.ok(badgeDetails);
    }
}