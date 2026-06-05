package com.dd.employee.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.dd.employee.entity.DesignationMasterEntity;

@Repository
public interface DesignationMasterRepository extends JpaRepository<DesignationMasterEntity, Long> {
    
    // Method 1: Check if a designation exists by name
    boolean existsByDesignationName(String designationName);
    
    // Internal helper needed for your Employee save logic lookups
    Optional<DesignationMasterEntity> findByDesignationName(String designationName);
}