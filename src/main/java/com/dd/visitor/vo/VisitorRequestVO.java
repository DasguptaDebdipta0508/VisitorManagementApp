package com.dd.visitor.vo;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.*;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class VisitorRequestVO {

    @NotBlank(message = "Visitor name cannot be empty")
    @Size(min = 2, max = 100)
    @JsonProperty("visitor_name")
    private String visitorName;

    @NotBlank(message = "Phone number cannot be empty")
    @Pattern(regexp = "^[0-9]{10}$", message = "Phone number must be exactly 10 digits")
    @JsonProperty("phone_number")
    private String phoneNumber;

    @Email(message = "Invalid email format")
    @JsonProperty("email")
    private String email;

    @NotBlank(message = "Purpose of visit cannot be empty")
    @Size(max = 255)
    @JsonProperty("purpose_of_visit")
    private String purposeOfVisit;

    @NotBlank(message = "Host employee email identifier is required")
    @Email
    @JsonProperty("host_employee_email")
    private String hostEmployeeEmail;

    @NotBlank(message = "Visitor webcam photo capture is mandatory")
    @JsonProperty("visitor_photo")
    private String visitorPhoto;
}