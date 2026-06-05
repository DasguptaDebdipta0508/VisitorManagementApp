package com.dd.employee.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeResponseDTO {

    private Long id; 
    private String firstName;
    private String lastName;
    private String department;
    private String designation;
    private Integer floor; 
    private String email;
    private String phoneNumber;

}