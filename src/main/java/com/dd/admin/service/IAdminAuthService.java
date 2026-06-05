package com.dd.admin.service;
import com.dd.admin.dto.LoginRequestDTO;
import com.dd.admin.dto.LoginResponseDTO;

public interface IAdminAuthService {
    LoginResponseDTO authenticate(LoginRequestDTO req);
}