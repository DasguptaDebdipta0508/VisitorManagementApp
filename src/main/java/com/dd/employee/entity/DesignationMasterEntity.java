package com.dd.employee.entity;

import com.dd.common.BaseEntity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "designations_master")
@Getter @Setter @ToString @AllArgsConstructor @NoArgsConstructor
public class DesignationMasterEntity extends BaseEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "designation_name", nullable = false, unique = true, length = 100)
    private String designationName;
}