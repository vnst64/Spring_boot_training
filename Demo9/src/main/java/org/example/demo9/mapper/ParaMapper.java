package org.example.demo9.mapper;

import org.example.demo9.dto.ParaMSDto;
import org.example.demo9.entity.ParaMS;
import org.mapstruct.Mapper;


@Mapper(componentModel = "spring")
public interface ParaMapper {
    //dto -> entity

    ParaMS toEntity(ParaMSDto paraMSDto);

    //entity -> dto
    //@Mapping(target = "ID", source = "id",ignore = true)
    ParaMSDto toDto(ParaMS  paraMS );
}
