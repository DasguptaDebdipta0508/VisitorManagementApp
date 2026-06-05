package com.dd.visitor.service;

import java.time.LocalDateTime;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.dd.exception.ResourceNotFoundException;
import com.dd.exception.ResourceAlreadyExistsException;
import com.dd.visitor.dto.VisitorResponseDTO;
import com.dd.visitor.entity.VisitorEntity;
import com.dd.visitor.mapper.VisitorMapper;
import com.dd.visitor.repository.VisitorRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class VisitorCheckoutServiceImpl implements IVisitorCheckoutService {

    private final VisitorRepository visitorRepository;
    private final VisitorMapper visitorMapper;

    // 1. Responsible for checkout either by scan or manual entry of badge token
    @Override
    @Transactional
    public VisitorResponseDTO processCheckout(String badgeNumber) {
        if (badgeNumber == null || badgeNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Badge token parameter is unreadable or empty.");
        }


        VisitorEntity visitor = visitorRepository.findByBadgeNumber(badgeNumber.trim())
                .orElseThrow(() -> new ResourceNotFoundException(
                    "No check-in record associated with badge token: " + badgeNumber));

       
        if (visitor.getCheckOutTime() != null) {
            throw new ResourceAlreadyExistsException("This visitor badge has already been checked out.");
        }

       
        visitor.setCheckOutTime(LocalDateTime.now());
        VisitorEntity updatedVisitor = visitorRepository.save(visitor);
        return visitorMapper.toResponseDTO(updatedVisitor);
        
        
    }
}