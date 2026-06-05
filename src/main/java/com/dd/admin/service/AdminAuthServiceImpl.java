package com.dd.admin.service;

import com.dd.admin.dto.*;
import com.dd.admin.repository.AdminAccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service @RequiredArgsConstructor
public class AdminAuthServiceImpl implements IAdminAuthService {
    private final AdminAccountRepository repo;
    private final BCryptPasswordEncoder encoder;

    //1. Authenticate admin login
    @Override
    public LoginResponseDTO authenticate(LoginRequestDTO req) {
        var admin = repo.findByUsername(req.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        boolean isMatch = encoder.matches(req.getPassword(), admin.getPassword());
        
        String name = (admin.getEmployee() != null) ? admin.getEmployee().getFirstName() : admin.getUsername();
        return new LoginResponseDTO(isMatch, isMatch ? name : null);
    }
}