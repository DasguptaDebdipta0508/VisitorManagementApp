package com.dd.admin.entity;

import com.dd.common.BaseEntity;
import com.dd.employee.entity.EmployeeEntity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "admin_accounts", indexes = {
	    @Index(name = "idx_admin_username", columnList = "username")
	})
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
@ToString(exclude = "employee")
public class AdminAccountEntity extends BaseEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false)
    private String password;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "phone_number", referencedColumnName = "phoneNumber", nullable = false)
    private EmployeeEntity employee;
}