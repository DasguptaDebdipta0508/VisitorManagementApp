package com.dd.visitor.bo;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class VisitorBO {
    private Long id;
    private String visitorName;
    private String phoneNumber;
    private String email;
    private String purposeOfVisit;
    private String badgeNumber;
    private LocalDateTime checkInTime;
    private LocalDateTime checkOutTime;
    private byte[] visitorPhoto; 
    private String hostEmployeeEmail;
    
    private String hostName;
    private String hostDepartment;
    private String hostFloor;
    private String qrCodeBase64;
}