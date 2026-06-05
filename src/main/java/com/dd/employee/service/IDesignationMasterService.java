package com.dd.employee.service;

import java.util.List;

import com.dd.employee.dto.DesignationMasterDTO;
import com.dd.employee.entity.DesignationMasterEntity;

public interface IDesignationMasterService {
    
    // 1: Add a designation
    DesignationMasterDTO addDesignation(String designationName);
    
    // 2: Check if designation exists
    boolean existsByDesignationName(String designationName);
    
    // 3: Get all designations (to populate your GUI dropdown)
    List<DesignationMasterDTO> getAllDesignations();
    
   // 4.required by Employee Service for clean domain lookup(called by employee service))
    DesignationMasterEntity getDesignationByName(String designationName);
}