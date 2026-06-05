package com.dd.employee.service;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.dd.employee.bo.EmployeeBO;
import com.dd.employee.dto.EmployeeRequestDTO;
import com.dd.employee.dto.EmployeeResponseDTO;
import com.dd.employee.entity.DesignationMasterEntity;
import com.dd.employee.entity.EmployeeEntity;
import com.dd.employee.mapper.EmployeeMapper;
import com.dd.employee.repository.EmployeeRepository;
import com.dd.exception.ResourceAlreadyExistsException;
import com.dd.exception.ResourceNotFoundException;
import com.dd.utility.StringNormalizeUtil;

import lombok.RequiredArgsConstructor;
@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class EmployeeServiceImpl implements IEmployeeService {

	
	private final EmployeeRepository empRepo;
	private final EmployeeMapper empMapper;
    private final IDesignationMasterService designationService;
    private final StringNormalizeUtil stringUtil;
	
	//1. SAVE EMPLOYEE DETAILS
	@Override
	@Transactional
	public EmployeeResponseDTO saveEmployeeDetails(EmployeeRequestDTO employeeRequestDTO) {
		
		// Normalize email before processing
        String normalizedEmail = stringUtil.toTrimmedLowerCase(employeeRequestDTO.getEmail(), "Email cannot be empty");
        employeeRequestDTO.setEmail(normalizedEmail);
		
		EmployeeBO bo = empMapper.toBO(employeeRequestDTO);
		EmployeeEntity entity = empMapper.toEntity(bo);
		DesignationMasterEntity managedDesignation = designationService.getDesignationByName(bo.getDesignation());
	    entity.setDesignation(managedDesignation);
	    EmployeeEntity savedEntity = empRepo.save(entity);
		EmployeeResponseDTO savedResponseDTO = empMapper.toResponseDTO(savedEntity);
		return savedResponseDTO;
	    
	}

	//2. GET EMPLOYEE DETAILS BY EMAIL
	@Override
	public EmployeeResponseDTO getEmployeeByEmail(String email) {
		
		// Normalize search query
        String normalized = stringUtil.toTrimmedLowerCase(email, "Email parameter cannot be empty");
		
		EmployeeEntity entity = empRepo.findByEmail(normalized)
									   .orElseThrow(() -> new ResourceNotFoundException("Employee with email: " + email + ": not found"));
		EmployeeResponseDTO responseDTO = empMapper.toResponseDTO(entity);
		return responseDTO;
	}

	//3. GET EMPLOYEE DETAILS BY PHONE NUMBER
	@Override
	public EmployeeResponseDTO getEmployeeByPhoneNumber(String phoneNumber) {
		
		EmployeeEntity entity = empRepo.findByPhoneNumber(phoneNumber)
									   .orElseThrow(() -> new ResourceNotFoundException("Employee with phone number: " + phoneNumber + ": not found"));
		EmployeeResponseDTO responseDTO = empMapper.toResponseDTO(entity);
		return responseDTO;
	}

	//4. UPDATE EMPLOYEE DETAILS
	@Override
	@Transactional
	public EmployeeResponseDTO updateEmployeeDetails(String phoneNumber, EmployeeRequestDTO employeeRequestDTO) {
		
		//Normalize email before processing
		String newEmail = stringUtil.toTrimmedLowerCase(employeeRequestDTO.getEmail(), "Email cannot be empty");
		employeeRequestDTO.setEmail(newEmail);
		
		
		
		EmployeeEntity existingEntity = empRepo.findByPhoneNumber(phoneNumber)
				 								.orElseThrow(() -> new ResourceNotFoundException("Employee with phone number: " + phoneNumber + ": not found"));
		
		if (!existingEntity.getPhoneNumber().equals(employeeRequestDTO.getPhoneNumber()))
		{
	        empRepo.findByPhoneNumber(employeeRequestDTO.getPhoneNumber()).ifPresent(s -> {
	            throw new ResourceAlreadyExistsException("The new phone number is already registered to another employee.");
	        });
	    }
		
		
		if (!existingEntity.getEmail().equals(employeeRequestDTO.getEmail())) 
		{
	        empRepo.findByEmail(employeeRequestDTO.getEmail()).ifPresent(s -> {
	            throw new ResourceAlreadyExistsException("The new email is already registered to another employee.");
	        });
	    }
		
		DesignationMasterEntity managedDesignation = designationService.getDesignationByName(employeeRequestDTO.getDesignation());
		
		existingEntity.setFirstName(employeeRequestDTO.getFirstName());
	    existingEntity.setLastName(employeeRequestDTO.getLastName());
	    existingEntity.setDepartment(employeeRequestDTO.getDepartment());
	    existingEntity.setDesignation(managedDesignation);
	    existingEntity.setFloor(employeeRequestDTO.getFloor());
	    existingEntity.setEmail(employeeRequestDTO.getEmail());
	    existingEntity.setPhoneNumber(employeeRequestDTO.getPhoneNumber());
		
		
	    EmployeeEntity savedEntity = empRepo.save(existingEntity);
		EmployeeResponseDTO responseDTO = empMapper.toResponseDTO(savedEntity);
		return responseDTO;
	}
	
	//5. SEARCH EMPLOYEES FOR DROPDOWN
	@Override
    public Page<EmployeeResponseDTO> searchEmployeesForDropdown(String keyword, Pageable pageable) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return Page.empty(pageable);
        }
        
        String sanitizedKeyword = keyword.trim();
        Page<EmployeeEntity> matches;

        // Logic switches based on input type
        if (sanitizedKeyword.matches("\\d+")) {
            matches = empRepo.findByEmailContainingIgnoreCase(sanitizedKeyword, pageable);
        } else {
            matches = empRepo.findByPhoneNumberContaining(sanitizedKeyword, pageable);
        }
        
        // Use .map() to convert the page of entities to a page of DTOs efficiently
        return matches.map(empMapper::toResponseDTO);
    }

}
