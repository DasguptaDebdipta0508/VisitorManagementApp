package com.dd.visitor.mapper;

import com.dd.employee.entity.EmployeeEntity;
import com.dd.visitor.bo.VisitorBO;
import com.dd.visitor.dto.VisitorRequestDTO;
import com.dd.visitor.dto.VisitorResponseDTO;
import com.dd.visitor.entity.VisitorEntity;
import com.dd.visitor.vo.VisitorRequestVO;
import com.dd.visitor.vo.VisitorResponseVO;
import java.util.Arrays;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-06T00:09:32+0530",
    comments = "version: 1.6.3, compiler: Eclipse JDT (IDE) 3.45.0.v20260224-0835, environment: Java 21.0.10 (Oracle Corporation)"
)
@Component
public class VisitorMapperImpl implements VisitorMapper {

    @Override
    public VisitorRequestDTO toRequestDTO(VisitorRequestVO vo) {
        if ( vo == null ) {
            return null;
        }

        VisitorRequestDTO visitorRequestDTO = new VisitorRequestDTO();

        visitorRequestDTO.setEmail( vo.getEmail() );
        visitorRequestDTO.setHostEmployeeEmail( vo.getHostEmployeeEmail() );
        visitorRequestDTO.setPhoneNumber( vo.getPhoneNumber() );
        visitorRequestDTO.setPurposeOfVisit( vo.getPurposeOfVisit() );
        visitorRequestDTO.setVisitorName( vo.getVisitorName() );
        visitorRequestDTO.setVisitorPhoto( vo.getVisitorPhoto() );

        return visitorRequestDTO;
    }

    @Override
    public VisitorResponseVO toResponseVO(VisitorResponseDTO dto) {
        if ( dto == null ) {
            return null;
        }

        VisitorResponseVO visitorResponseVO = new VisitorResponseVO();

        visitorResponseVO.setBadgeNumber( dto.getBadgeNumber() );
        visitorResponseVO.setCheckInTime( dto.getCheckInTime() );
        visitorResponseVO.setCheckOutTime( dto.getCheckOutTime() );
        visitorResponseVO.setEmail( dto.getEmail() );
        visitorResponseVO.setHostDepartment( dto.getHostDepartment() );
        visitorResponseVO.setHostEmployeeEmail( dto.getHostEmployeeEmail() );
        visitorResponseVO.setHostFloor( dto.getHostFloor() );
        visitorResponseVO.setHostName( dto.getHostName() );
        visitorResponseVO.setId( dto.getId() );
        visitorResponseVO.setPhoneNumber( dto.getPhoneNumber() );
        visitorResponseVO.setPurposeOfVisit( dto.getPurposeOfVisit() );
        visitorResponseVO.setQrCodeBase64( dto.getQrCodeBase64() );
        visitorResponseVO.setVisitorName( dto.getVisitorName() );
        visitorResponseVO.setVisitorPhoto( dto.getVisitorPhoto() );

        return visitorResponseVO;
    }

    @Override
    public VisitorBO toBO(VisitorRequestDTO dto) {
        if ( dto == null ) {
            return null;
        }

        VisitorBO visitorBO = new VisitorBO();

        visitorBO.setVisitorPhoto( base64ToByteArray( dto.getVisitorPhoto() ) );
        visitorBO.setEmail( dto.getEmail() );
        visitorBO.setHostEmployeeEmail( dto.getHostEmployeeEmail() );
        visitorBO.setPhoneNumber( dto.getPhoneNumber() );
        visitorBO.setPurposeOfVisit( dto.getPurposeOfVisit() );
        visitorBO.setVisitorName( dto.getVisitorName() );

        return visitorBO;
    }

    @Override
    public VisitorResponseDTO toResponseDTO(VisitorBO bo) {
        if ( bo == null ) {
            return null;
        }

        VisitorResponseDTO visitorResponseDTO = new VisitorResponseDTO();

        visitorResponseDTO.setVisitorPhoto( byteArrayToBase64( bo.getVisitorPhoto() ) );
        visitorResponseDTO.setBadgeNumber( bo.getBadgeNumber() );
        visitorResponseDTO.setCheckInTime( bo.getCheckInTime() );
        visitorResponseDTO.setCheckOutTime( bo.getCheckOutTime() );
        visitorResponseDTO.setEmail( bo.getEmail() );
        visitorResponseDTO.setHostDepartment( bo.getHostDepartment() );
        visitorResponseDTO.setHostEmployeeEmail( bo.getHostEmployeeEmail() );
        visitorResponseDTO.setHostFloor( bo.getHostFloor() );
        visitorResponseDTO.setHostName( bo.getHostName() );
        visitorResponseDTO.setId( bo.getId() );
        visitorResponseDTO.setPhoneNumber( bo.getPhoneNumber() );
        visitorResponseDTO.setPurposeOfVisit( bo.getPurposeOfVisit() );
        visitorResponseDTO.setQrCodeBase64( bo.getQrCodeBase64() );
        visitorResponseDTO.setVisitorName( bo.getVisitorName() );

        return visitorResponseDTO;
    }

    @Override
    public VisitorResponseDTO toResponseDTO(VisitorEntity entity) {
        if ( entity == null ) {
            return null;
        }

        VisitorResponseDTO visitorResponseDTO = new VisitorResponseDTO();

        visitorResponseDTO.setHostEmployeeEmail( entityHostEmployeeEmail( entity ) );
        visitorResponseDTO.setHostDepartment( entityHostEmployeeDepartment( entity ) );
        visitorResponseDTO.setHostFloor( integerToString( entityHostEmployeeFloor( entity ) ) );
        visitorResponseDTO.setVisitorPhoto( byteArrayToBase64( entity.getVisitorPhoto() ) );
        visitorResponseDTO.setBadgeNumber( entity.getBadgeNumber() );
        visitorResponseDTO.setCheckInTime( entity.getCheckInTime() );
        visitorResponseDTO.setCheckOutTime( entity.getCheckOutTime() );
        visitorResponseDTO.setEmail( entity.getEmail() );
        visitorResponseDTO.setId( entity.getId() );
        visitorResponseDTO.setPhoneNumber( entity.getPhoneNumber() );
        visitorResponseDTO.setPurposeOfVisit( entity.getPurposeOfVisit() );
        visitorResponseDTO.setVisitorName( entity.getVisitorName() );

        visitorResponseDTO.setHostName( entity.getHostEmployee() != null ? entity.getHostEmployee().getFirstName() + " " + entity.getHostEmployee().getLastName() : null );

        return visitorResponseDTO;
    }

    @Override
    public VisitorBO toBO(VisitorEntity entity) {
        if ( entity == null ) {
            return null;
        }

        VisitorBO visitorBO = new VisitorBO();

        visitorBO.setHostEmployeeEmail( entityHostEmployeeEmail( entity ) );
        visitorBO.setHostDepartment( entityHostEmployeeDepartment( entity ) );
        visitorBO.setHostFloor( integerToString( entityHostEmployeeFloor( entity ) ) );
        visitorBO.setBadgeNumber( entity.getBadgeNumber() );
        visitorBO.setCheckInTime( entity.getCheckInTime() );
        visitorBO.setCheckOutTime( entity.getCheckOutTime() );
        visitorBO.setEmail( entity.getEmail() );
        visitorBO.setId( entity.getId() );
        visitorBO.setPhoneNumber( entity.getPhoneNumber() );
        visitorBO.setPurposeOfVisit( entity.getPurposeOfVisit() );
        visitorBO.setVisitorName( entity.getVisitorName() );
        byte[] visitorPhoto = entity.getVisitorPhoto();
        if ( visitorPhoto != null ) {
            visitorBO.setVisitorPhoto( Arrays.copyOf( visitorPhoto, visitorPhoto.length ) );
        }

        visitorBO.setHostName( entity.getHostEmployee() != null ? entity.getHostEmployee().getFirstName() + " " + entity.getHostEmployee().getLastName() : null );

        return visitorBO;
    }

    @Override
    public VisitorEntity toEntity(VisitorBO bo) {
        if ( bo == null ) {
            return null;
        }

        VisitorEntity visitorEntity = new VisitorEntity();

        visitorEntity.setHostEmployee( stringToEmployeeEntity( bo.getHostEmployeeEmail() ) );
        visitorEntity.setBadgeNumber( bo.getBadgeNumber() );
        visitorEntity.setCheckInTime( bo.getCheckInTime() );
        visitorEntity.setCheckOutTime( bo.getCheckOutTime() );
        visitorEntity.setEmail( bo.getEmail() );
        visitorEntity.setId( bo.getId() );
        visitorEntity.setPhoneNumber( bo.getPhoneNumber() );
        visitorEntity.setPurposeOfVisit( bo.getPurposeOfVisit() );
        visitorEntity.setVisitorName( bo.getVisitorName() );
        byte[] visitorPhoto = bo.getVisitorPhoto();
        if ( visitorPhoto != null ) {
            visitorEntity.setVisitorPhoto( Arrays.copyOf( visitorPhoto, visitorPhoto.length ) );
        }

        return visitorEntity;
    }

    private String entityHostEmployeeEmail(VisitorEntity visitorEntity) {
        EmployeeEntity hostEmployee = visitorEntity.getHostEmployee();
        if ( hostEmployee == null ) {
            return null;
        }
        return hostEmployee.getEmail();
    }

    private String entityHostEmployeeDepartment(VisitorEntity visitorEntity) {
        EmployeeEntity hostEmployee = visitorEntity.getHostEmployee();
        if ( hostEmployee == null ) {
            return null;
        }
        return hostEmployee.getDepartment();
    }

    private Integer entityHostEmployeeFloor(VisitorEntity visitorEntity) {
        EmployeeEntity hostEmployee = visitorEntity.getHostEmployee();
        if ( hostEmployee == null ) {
            return null;
        }
        return hostEmployee.getFloor();
    }
}
