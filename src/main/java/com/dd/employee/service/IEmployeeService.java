package com.dd.employee.service;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;

import com.dd.employee.dto.EmployeeRequestDTO;
import com.dd.employee.dto.EmployeeResponseDTO;

public interface IEmployeeService {
	// 1. SAVE EMPLOYEE DETAILS
	public EmployeeResponseDTO saveEmployeeDetails(EmployeeRequestDTO employeeRequestDTO);
	//2. GET EMPLOYEE DETAILS BY EMAIL
	public EmployeeResponseDTO getEmployeeByEmail(String email);
	//3. GET EMPLOYEE DETAILS BY PHONE NUMBER
	public EmployeeResponseDTO getEmployeeByPhoneNumber(String phoneNumber);
	//4. UPDATE EMPLOYEE DETAILS BY PHONE NUMBER
	public EmployeeResponseDTO updateEmployeeDetails(String phoneNumber, EmployeeRequestDTO employeeRequestDTO);
	//5. list of users for dropdown
	Page<EmployeeResponseDTO> searchEmployeesForDropdown(String keyword, Pageable pageable);

}
