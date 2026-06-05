package com.dd.employee.controller;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.dd.employee.dto.EmployeeRequestDTO;
import com.dd.employee.dto.EmployeeResponseDTO;
import com.dd.employee.mapper.EmployeeMapper;
import com.dd.employee.service.IEmployeeService;
import com.dd.employee.vo.EmployeeRequestVO;
import com.dd.employee.vo.EmployeeResponseVO;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
@RestController
@RequestMapping("/v1/api/employee")
@RequiredArgsConstructor
@Tag(name = "Employee Management", description = "Manage company staff and host data")
public class EmployeeController {
	
	
	private final IEmployeeService empService;
	private final EmployeeMapper empMapper;
	
	
	// 1. SAVE EMPLOYEE DETAILS
	@PostMapping("/save")
	@Operation(summary = "Create employee", description = "Adds a new employee to the database.")
    @ApiResponses({
        @ApiResponse(responseCode = "201", description = "Employee created"),
        @ApiResponse(responseCode = "400", description = "Bad Request: Validation failed"),
        @ApiResponse(responseCode = "409", description = "Email or phone already exists")
    })
	public ResponseEntity<EmployeeResponseVO> saveEmployeeDetails(@Valid @RequestBody EmployeeRequestVO employeeRequestVO) {
		
		EmployeeRequestDTO employeeRequestDTO = empMapper.toRequestDTO(employeeRequestVO);
		EmployeeResponseDTO savedEmployeeDetails = empService.saveEmployeeDetails(employeeRequestDTO);
		EmployeeResponseVO savedEmployeeDetailsVO = empMapper.toResponseVO(savedEmployeeDetails);
		return new ResponseEntity<>(savedEmployeeDetailsVO, HttpStatus.CREATED);
		
	}

	//2. GET EMPLOYEE DETAILS BY EMAIL
	@GetMapping("/getByEmail/{email:.+}")
	@Operation(summary = "Get employee by email", description = "Fetch unique employee profile using their email address.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Employee found"),
        @ApiResponse(responseCode = "404", description = "Employee not found with provided email")
    })
	public ResponseEntity<EmployeeResponseVO> getEmployeeByEmail(@PathVariable String email) {
		
		EmployeeResponseDTO employeeByEmail = empService.getEmployeeByEmail(email);
		EmployeeResponseVO employeeResponseVO = empMapper.toResponseVO(employeeByEmail);
		return ResponseEntity.ok(employeeResponseVO);
	}

	
	//3. GET EMPLOYEE DETAILS BY PHONE NUMBER
	@GetMapping("/getByPhoneNumber/{phoneNumber}")
	@Operation(summary = "Get employee by phone number", description = "Fetch unique employee profile using their phone number.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Employee found"),
        @ApiResponse(responseCode = "404", description = "Employee not found with provided phone")
    })
	public ResponseEntity<EmployeeResponseVO> getEmployeeByPhoneNumber(@PathVariable String phoneNumber) {
		
		EmployeeResponseDTO employeeByPhoneNumber = empService.getEmployeeByPhoneNumber(phoneNumber);
		EmployeeResponseVO employeeResponseVO = empMapper.toResponseVO(employeeByPhoneNumber);
		return ResponseEntity.ok(employeeResponseVO);
	}

	//4. UPDATE EMPLOYEE DETAILS BY PHONE NUMBER
	@PutMapping("/update/{phoneNumber}")
	@Operation(summary = "Update employee details", description = "Updates fields for an existing employee identified by phone.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Update successful"),
        @ApiResponse(responseCode = "404", description = "Employee to update not found"),
        @ApiResponse(responseCode = "400", description = "Invalid input data")
    })
	public ResponseEntity<EmployeeResponseVO> updateEmployeeDetails(@PathVariable String phoneNumber, @Valid @RequestBody EmployeeRequestVO employeeRequestVO) {

		EmployeeRequestDTO employeeRequestDTO = empMapper.toRequestDTO(employeeRequestVO);
		EmployeeResponseDTO updatedEmployeeDetails = empService.updateEmployeeDetails(phoneNumber, employeeRequestDTO);
		EmployeeResponseVO employeeResponseVO = empMapper.toResponseVO(updatedEmployeeDetails);
		return ResponseEntity.ok(employeeResponseVO);
	}
	
	// 5. AUTOCOMPLETE SEARCH FOR VISITOR HOST DROPDOWN
	@GetMapping("/search")
	@Operation(summary = "Autocomplete search", description = "Search for employees by partial keyword for host dropdowns.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Search results returned"),
        @ApiResponse(responseCode = "204", description = "No employees found matching keyword")
    })
	public ResponseEntity<Page<EmployeeResponseDTO>> searchEmployees(
	        @RequestParam String keyword,
	        @PageableDefault(size = 5) Pageable pageable) { // Force small size for UI
	    return ResponseEntity.ok(empService.searchEmployeesForDropdown(keyword, pageable));
	}

}
