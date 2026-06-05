package com.dd.admin.controller;

import com.dd.admin.dto.*;
import com.dd.admin.service.IAdminAuthService;

import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/api/admin/auth")
@RequiredArgsConstructor
@Tag(name = "Authentication", description = "Admin login and authentication operations")
public class AdminAuthController {
    private final IAdminAuthService authService;

    @PostMapping("/login")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Login successful: Session token returned"),
        @ApiResponse(responseCode = "401", description = "Unauthorized: Invalid username or password"),
        @ApiResponse(responseCode = "500", description = "Internal Server Error: Authentication service unavailable")
    })
    public LoginResponseDTO login(@RequestBody LoginRequestDTO req) {
        return authService.authenticate(req);
    }
}