package com.dd.visitor.vo;

import java.time.LocalDateTime;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class VisitorResponseVO {

    @JsonProperty("id")
    private Long id;

    @JsonProperty("visitor_name")
    private String visitorName;

    @JsonProperty("phone_number")
    private String phoneNumber;

    @JsonProperty("email")
    private String email;

    @JsonProperty("purpose_of_visit")
    private String purposeOfVisit;

    @JsonProperty("badge_number")
    private String badgeNumber;

    @JsonProperty("check_in_time")
    private LocalDateTime checkInTime;

    @JsonProperty("check_out_time")
    private LocalDateTime checkOutTime;

    @JsonProperty("visitor_photo")
    private String visitorPhoto; 

    @JsonProperty("host_employee_email")
    private String hostEmployeeEmail;

   
    @JsonProperty("host_name")
    private String hostName;

    @JsonProperty("host_department")
    private String hostDepartment;

    @JsonProperty("host_floor")
    private String hostFloor;

    @JsonProperty("qr_code_base64")
    private String qrCodeBase64;
}