package com.dd.employee.mapper;

import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import com.dd.employee.dto.DesignationMasterDTO;
import com.dd.employee.entity.DesignationMasterEntity;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface DesignationMapper {

    // Convert single entity to DTO
    DesignationMasterDTO toDTO(DesignationMasterEntity entity);
    
    // Convert a list of entities to a list of DTOs (Perfect for your getAll endpoint!)
    List<DesignationMasterDTO> toDTOList(List<DesignationMasterEntity> entities);
}