package com.dd.visitor.entity;

import java.time.LocalDateTime;

import com.dd.common.BaseEntity;
import com.dd.employee.entity.EmployeeEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.NoArgsConstructor;
import jakarta.persistence.Index;

@Entity
@Table(name = "visitors", indexes = {
	    @Index(name = "idx_visitor_badge", columnList = "badge_number"),
	    @Index(name = "idx_visitor_phone", columnList = "phone_number"),
	    @Index(name = "idx_visitor_host", columnList = "host_employee_id") // Indexing the Foreign Key
	})
@Getter @Setter
@ToString(exclude = "hostEmployee")
@AllArgsConstructor @NoArgsConstructor
public class VisitorEntity extends BaseEntity{
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "visitor_name", nullable = false, length = 100)
    private String visitorName;
    
    @Column(name = "phone_number", nullable = false, length = 15)
    private String phoneNumber;
    
    @Column(name = "email", length = 100)
    private String email;
    
    @Column(name = "purpose_of_visit", nullable = false, length = 255)
    private String purposeOfVisit;
    
    @Column(name = "badge_number", unique = true, length = 50)
    private String badgeNumber;
    
    @Column(name = "check_in_time", nullable = false)
    private LocalDateTime checkInTime;
    
    @Column(name = "check_out_time")
    private LocalDateTime checkOutTime;
    
    @Lob
    @Column(name = "visitor_photo", columnDefinition = "LONGBLOB") 
    private byte[] visitorPhoto; // later we will move this to AWS S3 bucket storage and save the url in db
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "host_employee_id", nullable = false)
    private EmployeeEntity hostEmployee;
}