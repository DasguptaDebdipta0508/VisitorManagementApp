package com.dd.visitor.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.ReportingPolicy;

import com.dd.employee.entity.EmployeeEntity;
import com.dd.visitor.bo.VisitorBO;
import com.dd.visitor.dto.VisitorRequestDTO;
import com.dd.visitor.dto.VisitorResponseDTO;
import com.dd.visitor.entity.VisitorEntity;
import com.dd.visitor.vo.VisitorRequestVO;
import com.dd.visitor.vo.VisitorResponseVO;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface VisitorMapper {

  
    VisitorRequestDTO toRequestDTO(VisitorRequestVO vo);

    VisitorResponseVO toResponseVO(VisitorResponseDTO dto);


    @Mapping(target = "id", ignore = true)
    @Mapping(target = "badgeNumber", ignore = true)
    @Mapping(target = "checkInTime", ignore = true)
    @Mapping(target = "checkOutTime", ignore = true)
    @Mapping(target = "hostName", ignore = true)
    @Mapping(target = "hostDepartment", ignore = true)
    @Mapping(target = "hostFloor", ignore = true)
    @Mapping(target = "qrCodeBase64", ignore = true)
    @Mapping(target = "visitorPhoto", source = "visitorPhoto", qualifiedByName = "base64ToByteArray")
    VisitorBO toBO(VisitorRequestDTO dto);

    @Mapping(target = "visitorPhoto", source = "visitorPhoto", qualifiedByName = "byteArrayToBase64")
    VisitorResponseDTO toResponseDTO(VisitorBO bo);


    @Mapping(target = "hostEmployeeEmail", source = "hostEmployee.email")
    @Mapping(target = "hostName", expression = "java(entity.getHostEmployee() != null ? entity.getHostEmployee().getFirstName() + \" \" + entity.getHostEmployee().getLastName() : null)")
    @Mapping(target = "hostDepartment", source = "hostEmployee.department")
    @Mapping(target = "hostFloor", source = "hostEmployee.floor", qualifiedByName = "integerToString")
    @Mapping(target = "visitorPhoto", source = "visitorPhoto", qualifiedByName = "byteArrayToBase64")
    VisitorResponseDTO toResponseDTO(VisitorEntity entity);

    @Mapping(target = "hostEmployeeEmail", source = "hostEmployee.email")
    @Mapping(target = "hostName", expression = "java(entity.getHostEmployee() != null ? entity.getHostEmployee().getFirstName() + \" \" + entity.getHostEmployee().getLastName() : null)")
    @Mapping(target = "hostDepartment", source = "hostEmployee.department")
    @Mapping(target = "hostFloor", source = "hostEmployee.floor", qualifiedByName = "integerToString")
    VisitorBO toBO(VisitorEntity entity);

    @Mapping(target = "hostEmployee", source = "hostEmployeeEmail", qualifiedByName = "stringToEmployeeEntity")
    VisitorEntity toEntity(VisitorBO bo);



    @Named("base64ToByteArray")
    default byte[] base64ToByteArray(String base64Photo) {
        if (base64Photo == null || base64Photo.trim().isEmpty()) {
            return null;
        }
        if (base64Photo.contains(",")) {
            base64Photo = base64Photo.split(",")[1];
        }
        return java.util.Base64.getDecoder().decode(base64Photo.trim());
    }

    @Named("byteArrayToBase64")
    default String byteArrayToBase64(byte[] photoBytes) {
        if (photoBytes == null || photoBytes.length == 0) {
            return null;
        }
        return "data:image/jpeg;base64," + java.util.Base64.getEncoder().encodeToString(photoBytes);
    }

    @Named("stringToEmployeeEntity")
    default EmployeeEntity stringToEmployeeEntity(String hostEmployeeEmail) {
        if (hostEmployeeEmail == null || hostEmployeeEmail.trim().isEmpty()) {
            return null;
        }
        EmployeeEntity hostEmployee = new EmployeeEntity();
        hostEmployee.setEmail(hostEmployeeEmail.trim().toLowerCase());
        return hostEmployee;
    }


    @Named("integerToString")
    default String integerToString(Integer floor) {
        return floor != null ? floor.toString() : null;
    }
}