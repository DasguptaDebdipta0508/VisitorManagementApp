package com.dd.employee.service;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.dd.employee.dto.DesignationMasterDTO;
import com.dd.employee.entity.DesignationMasterEntity;
import com.dd.employee.mapper.DesignationMapper;
import com.dd.employee.repository.DesignationMasterRepository;
import com.dd.exception.ResourceAlreadyExistsException;
import com.dd.exception.ResourceNotFoundException;
import com.dd.utility.StringNormalizeUtil;

import lombok.RequiredArgsConstructor;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class DesignationMasterServiceImpl implements IDesignationMasterService {

    private final DesignationMasterRepository designationRepository;
    private final DesignationMapper designationMapper;
    private final StringNormalizeUtil stringUtil;

    // 1. ADD NEW DESIGNATION
    @Override
    @Transactional 
    public DesignationMasterDTO addDesignation(String designationName) {
        String formattedName = stringUtil.toTrimmedUpperCase(designationName, "Designation name cannot be empty");
        
        if (this.existsByDesignationName(formattedName)) {
            throw new ResourceAlreadyExistsException("Designation '" + formattedName + "' already exists");
        }

        DesignationMasterEntity designationEntity = new DesignationMasterEntity();
        designationEntity.setDesignationName(formattedName);
                
        return designationMapper.toDTO(designationRepository.save(designationEntity));
   
    }

    // 2. CHECK IF DESIGNATION NAME EXISTS
    @Override
    public boolean existsByDesignationName(String designationName) {
        if (designationName == null || designationName.trim().isEmpty()) {
            return false;
        }
        return designationRepository.existsByDesignationName(stringUtil.toTrimmedUpperCase(designationName));
    }

    // 3. GET ALL DESIGNATIONS
    @Override
    public List<DesignationMasterDTO> getAllDesignations() {
        List<DesignationMasterEntity> allDesignationEntity = designationRepository.findAll();
        List<DesignationMasterDTO> allDesignationDTO = designationMapper.toDTOList(allDesignationEntity);
        return allDesignationDTO;
    }

    // 4. GET DESIGNATION BY NAME
    @Override
    public DesignationMasterEntity getDesignationByName(String designationName) {
        String formattedName = stringUtil.toTrimmedUpperCase(designationName, "Designation name parameter cannot be empty");
        
        return designationRepository.findByDesignationName(formattedName)
                .orElseThrow(() -> new ResourceNotFoundException("Designation '" + designationName + "' does not exist in the master system configuration."));
    }
}