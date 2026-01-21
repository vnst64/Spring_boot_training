package com.example.demo.mapper;

import com.example.demo.dto.ParaMSDto;
import com.example.demo.entity.ParaMS;
import org.mapstruct.Mapper;
import org.springframework.stereotype.Component;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ParaMSMapper {

    //entity -> dto
    ParaMSDto toDto(ParaMS entity);

    //dto -> entity
    ParaMS toEntity(ParaMSDto dto);

    List<ParaMSDto> toDtos(List<ParaMS> entities);

    List<ParaMS> toEntities(List<ParaMSDto> dtos);
}
