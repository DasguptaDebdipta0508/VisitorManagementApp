package com.dd.employee.vo;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.*;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeRequestVO {

    @NotBlank(message = "First name is required")
    @Size(min = 2, max = 50)
    @JsonProperty("first_name")
    private String firstName;

    @NotBlank(message = "Last name is required")
    @Size(min = 2, max = 50)
    @JsonProperty("last_name")
    private String lastName;

    @NotBlank(message = "Department selection is required")
    @JsonProperty("department")
    private String department;

    @NotBlank(message = "Designation is required")
    @JsonProperty("designation")
    private String designation;

    @NotBlank(message = "Floor identification number is required")
    @Pattern(regexp = "^[0-9]+$", message = "Floor must be a valid number")
    @JsonProperty("floor")
    private String floor; 
    
    @NotBlank(message = "Email address is required")
    @Email
    @JsonProperty("email_address")
    private String email;

    @NotBlank(message = "Phone number is required")
    @Pattern(regexp = "^[0-9]{10}$", message = "Phone number must be 10 digits")
    @JsonProperty("phone_number")
    private String phoneNumber;
}