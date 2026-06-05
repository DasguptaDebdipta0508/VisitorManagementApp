package com.dd.employee.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import com.dd.employee.bo.EmployeeBO;
import com.dd.employee.dto.EmployeeRequestDTO;
import com.dd.employee.dto.EmployeeResponseDTO;
import com.dd.employee.entity.DesignationMasterEntity;
import com.dd.employee.entity.EmployeeEntity;
import com.dd.employee.vo.EmployeeRequestVO;
import com.dd.employee.vo.EmployeeResponseVO;

@Mapper(componentModel = "spring", unmappedTargetPolicy = org.mapstruct.ReportingPolicy.IGNORE)
public interface EmployeeMapper {

    
    EmployeeBO toBO(EmployeeRequestDTO dto);
    EmployeeResponseDTO toResponseDTO(EmployeeBO bo);
    

    @Mapping(target = "designation", source = "designation.designationName")
    List<EmployeeResponseDTO> toResponseDTOList(List<EmployeeEntity> entities);
    
 // Convert Entity back to a flat text String for your business layers
    @Mapping(target = "designation", source = "designation.designationName")
    EmployeeBO toBO(EmployeeEntity entity);

    @Mapping(target = "designation", source = "designation.designationName")
    EmployeeResponseDTO toResponseDTO(EmployeeEntity entity);

    // Convert flat text String back into a proper database Entity shell object
    @Mapping(target = "designation", source = "designation", qualifiedByName = "stringToDesignationEntity")
    EmployeeEntity toEntity(EmployeeBO bo);

    @Named("stringToDesignationEntity")
    default DesignationMasterEntity stringToDesignationEntity(String designationName) 
    {
        if (designationName == null || designationName.trim().isEmpty()) 
        {
            return null;
        }
        DesignationMasterEntity designationMaster = new DesignationMasterEntity();
        designationMaster.setDesignationName(designationName.trim());
        return designationMaster;
    }

    
    @Mapping(target = "floor", source = "floor", qualifiedByName = "integerToString")
    EmployeeResponseVO toResponseVO(EmployeeResponseDTO dto);

    @Named("integerToString")
    default String integerToString(Integer floor) {
        return floor != null ? floor.toString() : null;
    }
    
    @Mapping(target = "floor", source = "floor", qualifiedByName = "stringToInteger")
    EmployeeRequestDTO toRequestDTO(EmployeeRequestVO vo);

    @Named("stringToInteger")
    default Integer stringToInteger(String floor) {
        if (floor == null || floor.trim().isEmpty()) 
        {
            return null;
        }
        try 
        {
            return Integer.parseInt(floor.trim());
        } 
        catch (NumberFormatException e) 
        {
            throw new IllegalArgumentException("Floor layout must be a valid numeric digit string");
        }
    }
}