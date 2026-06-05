package com.dd.visitor.service;

import com.dd.visitor.dto.VisitorResponseDTO;
import com.dd.visitor.entity.VisitorEntity;

public interface IVisitorBadgeService {
    String generateQRCodeStream(String badgeNumber);
    VisitorResponseDTO buildBadgeResponse(VisitorEntity savedEntity);
}