package com.dd.employee.mapper;

import com.dd.employee.dto.DesignationMasterDTO;
import com.dd.employee.entity.DesignationMasterEntity;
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
public class DesignationMapperImpl implements DesignationMapper {

    @Override
    public DesignationMasterDTO toDTO(DesignationMasterEntity entity) {
        if ( entity == null ) {
            return null;
        }

        DesignationMasterDTO designationMasterDTO = new DesignationMasterDTO();

        designationMasterDTO.setDesignationName( entity.getDesignationName() );
        designationMasterDTO.setId( entity.getId() );

        return designationMasterDTO;
    }

    @Override
    public List<DesignationMasterDTO> toDTOList(List<DesignationMasterEntity> entities) {
        if ( entities == null ) {
            return null;
        }

        List<DesignationMasterDTO> list = new ArrayList<DesignationMasterDTO>( entities.size() );
        for ( DesignationMasterEntity designationMasterEntity : entities ) {
            list.add( toDTO( designationMasterEntity ) );
        }

        return list;
    }
}
