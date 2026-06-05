package com.dd.employee.controller;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dd.employee.dto.DesignationMasterDTO;
import com.dd.employee.service.IDesignationMasterService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/v1/api/designations")
@RequiredArgsConstructor
@Tag(name = "Designation Management", description = "Endpoints for managing employee roles and designations")
public class DesignationMasterController {

    private final IDesignationMasterService designationService;

    // 1. ADD DESIGNATION
    @PostMapping("/add/{designationName}")
    @Operation(summary = "Add a new designation", description = "Registers a new designation in the master system.")
    @ApiResponses({
        @ApiResponse(responseCode = "201", description = "Designation created successfully"),
        @ApiResponse(responseCode = "400", description = "Bad Request: Designation name is invalid or empty"),
        @ApiResponse(responseCode = "409", description = "Conflict: Designation already exists")
    })
    public ResponseEntity<DesignationMasterDTO> addDesignation(@PathVariable String designationName) {
        DesignationMasterDTO savedDesignationDTO = designationService.addDesignation(designationName);
        return new ResponseEntity<>(savedDesignationDTO, HttpStatus.CREATED);
    }

    // 2. EXISTS BY DESIGNATION NAME 
    @GetMapping("/exists/{designationName}")
    @Operation(summary = "Check if designation exists", description = "Returns true if the designation name is already registered.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Status check successful"),
        @ApiResponse(responseCode = "400", description = "Bad Request: Parameter missing")
    })
    public ResponseEntity<Boolean> existsByDesignationName(@PathVariable String designationName) {
        boolean exists = designationService.existsByDesignationName(designationName);
        return ResponseEntity.ok(exists);
    }

    // 3. GET ALL DESIGNATIONS 
    @GetMapping("/all")
    @Operation(summary = "Get all designations", description = "Retrieves a list of all defined designations in the system.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "List retrieved successfully"),
        @ApiResponse(responseCode = "500", description = "Internal Server Error")
    })
    public ResponseEntity<List<DesignationMasterDTO>> getAllDesignations() {
        List<DesignationMasterDTO> designations = designationService.getAllDesignations();
        return ResponseEntity.ok(designations);
    }

}