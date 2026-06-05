package com.dd.employee.repository;

import java.util.Optional;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dd.employee.entity.EmployeeEntity;

@Repository
public interface EmployeeRepository extends JpaRepository<EmployeeEntity, Long> {
    
    Optional<EmployeeEntity> findByEmail(String email);
    Optional<EmployeeEntity> findByPhoneNumber(String phoneNumber);

    // 💡 NEW: Methods for the live dropdown autocomplete search
    // Use Pageable to limit results to a small set (e.g., top 10)
    Page<EmployeeEntity> findByEmailContainingIgnoreCase(String email, Pageable pageable);
    Page<EmployeeEntity> findByPhoneNumberContaining(String phoneNumber, Pageable pageable);
}