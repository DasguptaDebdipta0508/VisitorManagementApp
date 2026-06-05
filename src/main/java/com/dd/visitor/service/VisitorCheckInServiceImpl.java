package com.dd.visitor.service;

import java.time.LocalDateTime;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.dd.employee.entity.EmployeeEntity;
import com.dd.employee.repository.EmployeeRepository;
import com.dd.exception.ResourceNotFoundException;
import com.dd.utility.BadgeIdentifierGenerator;
import com.dd.utility.StringNormalizeUtil;
import com.dd.visitor.bo.VisitorBO;
import com.dd.visitor.dto.VisitorRequestDTO;
import com.dd.visitor.dto.VisitorResponseDTO;
import com.dd.visitor.entity.VisitorEntity;
import com.dd.visitor.mapper.VisitorMapper;
import com.dd.visitor.repository.VisitorRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class VisitorCheckInServiceImpl implements IVisitorCheckInService {

    private final VisitorRepository visitorRepository;
    private final EmployeeRepository employeeRepository;
    private final VisitorMapper visitorMapper;
    private final BadgeIdentifierGenerator badgeGenerator;
    private final IVisitorBadgeService badgeService; 
    private final StringNormalizeUtil stringUtil;

    // 1. Responsible for processing visitor check-in, including validation, badge generation, and persistence
    @Override
    @Transactional
    public VisitorResponseDTO saveVisitorDetails(VisitorRequestDTO requestDTO) {
    	
    	// Normalize the host email before looking it up
        String normalizedHostEmail = stringUtil.toTrimmedLowerCase(requestDTO.getHostEmployeeEmail(), "Host email is required");
        requestDTO.setHostEmployeeEmail(normalizedHostEmail);
        
        // Normalize the visitor email before processing
        String normalizedVisitorEmail = stringUtil.toTrimmedLowerCase(requestDTO.getEmail(), "Visitor email required");
        requestDTO.setEmail(normalizedVisitorEmail);
        
        VisitorBO bo = visitorMapper.toBO(requestDTO);
        
        
        EmployeeEntity host = employeeRepository.findByEmail(requestDTO.getHostEmployeeEmail())
                .orElseThrow(() -> new ResourceNotFoundException(
                    "Selected Host Employee (" + requestDTO.getHostEmployeeEmail() + ") was not found."));

        
        bo.setBadgeNumber(badgeGenerator.generateUniqueBadgeNumber());
        bo.setCheckInTime(LocalDateTime.now());

       
        VisitorEntity entity = visitorMapper.toEntity(bo);
        entity.setHostEmployee(host);
        
        VisitorEntity savedEntity = visitorRepository.save(entity);
        return badgeService.buildBadgeResponse(savedEntity);
    }
}