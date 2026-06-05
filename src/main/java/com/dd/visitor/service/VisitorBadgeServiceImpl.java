package com.dd.visitor.service;

import org.springframework.stereotype.Service;
import com.dd.utility.QRCodeGeneratorUtil;
import com.dd.visitor.dto.VisitorResponseDTO;
import com.dd.visitor.entity.VisitorEntity;
import com.dd.visitor.mapper.VisitorMapper;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class VisitorBadgeServiceImpl implements IVisitorBadgeService {

    private final QRCodeGeneratorUtil qrCodeUtil;
    private final VisitorMapper visitorMapper;

    // 1. Responsible for generating QR code stream based on visitor badge number and building the complete badge response
    @Override
    public String generateQRCodeStream(String badgeNumber) {
        return qrCodeUtil.generateQRCodeBase64(badgeNumber);
    }

    // 2. Builds the complete badge response including visitor details and QR code stream
    @Override
    public VisitorResponseDTO buildBadgeResponse(VisitorEntity savedEntity) {
        
        VisitorResponseDTO responseDTO = visitorMapper.toResponseDTO(savedEntity);
        
       
        String qrCodeBase64 = this.generateQRCodeStream(savedEntity.getBadgeNumber());
        responseDTO.setQrCodeBase64(qrCodeBase64);
        
        return responseDTO;
    }
}