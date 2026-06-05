package com.dd.visitor.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.dd.visitor.dto.VisitorRequestDTO;
import com.dd.visitor.dto.VisitorResponseDTO;
import com.dd.visitor.mapper.VisitorMapper;
import com.dd.visitor.service.IVisitorCheckInService;
import com.dd.visitor.service.IVisitorCheckoutService;
import com.dd.visitor.vo.VisitorRequestVO;
import com.dd.visitor.vo.VisitorResponseVO;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/v1/api/visitors") 
@RequiredArgsConstructor
@Tag(name = "Visitor Kiosk", description = "Operations for visitor check-in and checkout flow")
public class VisitorKioskController {

    private final IVisitorCheckInService checkInService;
    private final IVisitorCheckoutService checkoutService;
    private final VisitorMapper visitorMapper;

    
    @PostMapping("/check-in")
    @Operation(summary = "Check in a new visitor", description = "Validates host and registers visitor. Use this at the kiosk.")
    @ApiResponses({
        @ApiResponse(responseCode = "201", description = "Visitor checked in successfully"),
        @ApiResponse(responseCode = "400", description = "Invalid request or host not found")
    })
    public ResponseEntity<VisitorResponseVO> checkInVisitor(@Valid @RequestBody VisitorRequestVO requestVO) {
        VisitorRequestDTO requestDTO = visitorMapper.toRequestDTO(requestVO);
        VisitorResponseDTO responseDTO = checkInService.saveVisitorDetails(requestDTO);
        VisitorResponseVO responseVO = visitorMapper.toResponseVO(responseDTO);
        return new ResponseEntity<>(responseVO, HttpStatus.CREATED);
    }

   
    @PutMapping("/checkout/scan/{badgeNumber}")
    @Operation(summary = "Checkout via badge scan", description = "Triggered when a visitor scans their badge at the exit.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Checkout successful"),
        @ApiResponse(responseCode = "404", description = "Badge not found")
    })
    public ResponseEntity<VisitorResponseVO> scanCheckoutVisitor(@PathVariable String badgeNumber) {
        VisitorResponseDTO responseDTO = checkoutService.processCheckout(badgeNumber);
        VisitorResponseVO responseVO = visitorMapper.toResponseVO(responseDTO);
        return ResponseEntity.ok(responseVO);
    }

    
    @PutMapping("/checkout/manual/{badgeNumber}")
    @Operation(summary = "Checkout via manual badge number input", description = "Triggered when a visitor input the badge number at the exit.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Checkout successful"),
        @ApiResponse(responseCode = "404", description = "Badge not found")
    })
    public ResponseEntity<VisitorResponseVO> manualCheckoutVisitor(@PathVariable String badgeNumber) {
        VisitorResponseDTO responseDTO = checkoutService.processCheckout(badgeNumber);
        VisitorResponseVO responseVO = visitorMapper.toResponseVO(responseDTO);
        return ResponseEntity.ok(responseVO);
    }
}