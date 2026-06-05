package com.dd.employee.entity;

import com.dd.common.BaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.NoArgsConstructor;
import jakarta.persistence.Index;

@Entity
@Table(name = "employee_details", indexes = {
	    @Index(name = "idx_emp_email", columnList = "email"),
	    @Index(name = "idx_emp_phone", columnList = "phone_number")
	})
@Getter @Setter @AllArgsConstructor @NoArgsConstructor
@ToString(exclude = "designation")
public class EmployeeEntity extends BaseEntity{ 
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id; 
    
    @Column(name = "first_name", nullable = false)
    private String firstName;
    
    @Column(name = "last_name", nullable = false)
    private String lastName;
    
    @Column(name = "department", nullable = false)
    private String department;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "designation_id", referencedColumnName = "id", nullable = false)
    private DesignationMasterEntity designation;
    
    @Column(name = "floor", nullable = false)
    private Integer floor;
    
    @Column(name = "email", nullable = false, unique = true)
    private String email; 
    
    @Column(name = "phone_number", nullable = false, unique = true)
    private String phoneNumber;
}