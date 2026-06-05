package com.dd.visitor.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class VisitorRequestDTO {
    private String visitorName;
    private String phoneNumber;
    private String email;
    private String purposeOfVisit;
    private String hostEmployeeEmail;
    private String visitorPhoto;
}