package com.dd.visitor.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class VisitorResponseDTO {
    private Long id;
    private String visitorName;
    private String phoneNumber;
    private String email;
    private String purposeOfVisit;
    private String badgeNumber;
    private LocalDateTime checkInTime;
    private LocalDateTime checkOutTime;
    private String visitorPhoto;
    private String hostEmployeeEmail;
    
    // Carriers for the ID badge print engine
    private String hostName;
    private String hostDepartment;
    private String hostFloor;
    private String qrCodeBase64;
}