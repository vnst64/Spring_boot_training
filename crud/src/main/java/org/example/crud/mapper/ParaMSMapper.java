package org.example.crud.mapper;

import org.example.crud.dto.ParaMSDto;
import org.example.crud.entity.ParaMS;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ParaMSMapper {
    // entity -> Dto
    //@Mapping(target = "ID", source = "id", ignore = true)
    ParaMSDto toDto(ParaMS Entity);

    // Dto -> entity
    ParaMS toEntity(ParaMSDto Dto);
}
