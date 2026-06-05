package com.dd.employee.mapper;

import com.dd.employee.bo.EmployeeBO;
import com.dd.employee.dto.EmployeeRequestDTO;
import com.dd.employee.dto.EmployeeResponseDTO;
import com.dd.employee.entity.DesignationMasterEntity;
import com.dd.employee.entity.EmployeeEntity;
import com.dd.employee.vo.EmployeeRequestVO;
import com.dd.employee.vo.EmployeeResponseVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-06T00:09:32+0530",
    comments = "version: 1.6.3, compiler: Eclipse JDT (IDE) 3.45.0.v20260224-0835, environment: Java 21.0.10 (Oracle Corporation)"
)
@Component
public class EmployeeMapperImpl implements EmployeeMapper {

    @Override
    public EmployeeBO toBO(EmployeeRequestDTO dto) {
        if ( dto == null ) {
            return null;
        }

        EmployeeBO employeeBO = new EmployeeBO();

        employeeBO.setDepartment( dto.getDepartment() );
        employeeBO.setDesignation( dto.getDesignation() );
        employeeBO.setEmail( dto.getEmail() );
        employeeBO.setFirstName( dto.getFirstName() );
        employeeBO.setFloor( dto.getFloor() );
        employeeBO.setId( dto.getId() );
        employeeBO.setLastName( dto.getLastName() );
        employeeBO.setPhoneNumber( dto.getPhoneNumber() );

        return employeeBO;
    }

    @Override
    public EmployeeResponseDTO toResponseDTO(EmployeeBO bo) {
        if ( bo == null ) {
            return null;
        }

        EmployeeResponseDTO employeeResponseDTO = new EmployeeResponseDTO();

        employeeResponseDTO.setDepartment( bo.getDepartment() );
        employeeResponseDTO.setDesignation( bo.getDesignation() );
        employeeResponseDTO.setEmail( bo.getEmail() );
        employeeResponseDTO.setFirstName( bo.getFirstName() );
        employeeResponseDTO.setFloor( bo.getFloor() );
        employeeResponseDTO.setId( bo.getId() );
        employeeResponseDTO.setLastName( bo.getLastName() );
        employeeResponseDTO.setPhoneNumber( bo.getPhoneNumber() );

        return employeeResponseDTO;
    }

    @Override
    public List<EmployeeResponseDTO> toResponseDTOList(List<EmployeeEntity> entities) {
        if ( entities == null ) {
            return null;
        }

        List<EmployeeResponseDTO> list = new ArrayList<EmployeeResponseDTO>( entities.size() );
        for ( EmployeeEntity employeeEntity : entities ) {
            list.add( toResponseDTO( employeeEntity ) );
        }

        return list;
    }

    @Override
    public EmployeeBO toBO(EmployeeEntity entity) {
        if ( entity == null ) {
            return null;
        }

        EmployeeBO employeeBO = new EmployeeBO();

        employeeBO.setDesignation( entityDesignationDesignationName( entity ) );
        employeeBO.setDepartment( entity.getDepartment() );
        employeeBO.setEmail( entity.getEmail() );
        employeeBO.setFirstName( entity.getFirstName() );
        employeeBO.setFloor( entity.getFloor() );
        employeeBO.setId( entity.getId() );
        employeeBO.setLastName( entity.getLastName() );
        employeeBO.setPhoneNumber( entity.getPhoneNumber() );

        return employeeBO;
    }

    @Override
    public EmployeeResponseDTO toResponseDTO(EmployeeEntity entity) {
        if ( entity == null ) {
            return null;
        }

        EmployeeResponseDTO employeeResponseDTO = new EmployeeResponseDTO();

        employeeResponseDTO.setDesignation( entityDesignationDesignationName( entity ) );
        employeeResponseDTO.setDepartment( entity.getDepartment() );
        employeeResponseDTO.setEmail( entity.getEmail() );
        employeeResponseDTO.setFirstName( entity.getFirstName() );
        employeeResponseDTO.setFloor( entity.getFloor() );
        employeeResponseDTO.setId( entity.getId() );
        employeeResponseDTO.setLastName( entity.getLastName() );
        employeeResponseDTO.setPhoneNumber( entity.getPhoneNumber() );

        return employeeResponseDTO;
    }

    @Override
    public EmployeeEntity toEntity(EmployeeBO bo) {
        if ( bo == null ) {
            return null;
        }

        EmployeeEntity employeeEntity = new EmployeeEntity();

        employeeEntity.setDesignation( stringToDesignationEntity( bo.getDesignation() ) );
        employeeEntity.setDepartment( bo.getDepartment() );
        employeeEntity.setEmail( bo.getEmail() );
        employeeEntity.setFirstName( bo.getFirstName() );
        employeeEntity.setFloor( bo.getFloor() );
        employeeEntity.setId( bo.getId() );
        employeeEntity.setLastName( bo.getLastName() );
        employeeEntity.setPhoneNumber( bo.getPhoneNumber() );

        return employeeEntity;
    }

    @Override
    public EmployeeResponseVO toResponseVO(EmployeeResponseDTO dto) {
        if ( dto == null ) {
            return null;
        }

        EmployeeResponseVO employeeResponseVO = new EmployeeResponseVO();

        employeeResponseVO.setFloor( integerToString( dto.getFloor() ) );
        employeeResponseVO.setDepartment( dto.getDepartment() );
        employeeResponseVO.setDesignation( dto.getDesignation() );
        employeeResponseVO.setEmail( dto.getEmail() );
        employeeResponseVO.setFirstName( dto.getFirstName() );
        employeeResponseVO.setLastName( dto.getLastName() );
        employeeResponseVO.setPhoneNumber( dto.getPhoneNumber() );

        return employeeResponseVO;
    }

    @Override
    public EmployeeRequestDTO toRequestDTO(EmployeeRequestVO vo) {
        if ( vo == null ) {
            return null;
        }

        EmployeeRequestDTO employeeRequestDTO = new EmployeeRequestDTO();

        employeeRequestDTO.setFloor( stringToInteger( vo.getFloor() ) );
        employeeRequestDTO.setDepartment( vo.getDepartment() );
        employeeRequestDTO.setDesignation( vo.getDesignation() );
        employeeRequestDTO.setEmail( vo.getEmail() );
        employeeRequestDTO.setFirstName( vo.getFirstName() );
        employeeRequestDTO.setLastName( vo.getLastName() );
        employeeRequestDTO.setPhoneNumber( vo.getPhoneNumber() );

        return employeeRequestDTO;
    }

    private String entityDesignationDesignationName(EmployeeEntity employeeEntity) {
        DesignationMasterEntity designation = employeeEntity.getDesignation();
        if ( designation == null ) {
            return null;
        }
        return designation.getDesignationName();
    }
}
