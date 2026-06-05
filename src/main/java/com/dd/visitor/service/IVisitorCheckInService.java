package com.dd.visitor.service;

import com.dd.visitor.dto.VisitorRequestDTO;
import com.dd.visitor.dto.VisitorResponseDTO;

public interface IVisitorCheckInService {
    VisitorResponseDTO saveVisitorDetails(VisitorRequestDTO requestDTO);
}