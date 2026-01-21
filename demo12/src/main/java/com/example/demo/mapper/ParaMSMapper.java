package com.example.demo.mapper;

import com.example.demo.dto.ParaMSDto;
import com.example.demo.entity.ParaMS;
import org.mapstruct.Mapper;
import org.springframework.data.domain.Page;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ParaMSMapper {
    // entity -> dto
    ParaMSDto toDto(ParaMS paraMS);

    // dto -> entity
    ParaMS toEntity(ParaMSDto paraMSDto);

    // List<Entity> -> List<Dto>
    List<ParaMSDto> toDtos(List<ParaMS> paraMS);

    // List<Dto> -> List<Entity>
    List<ParaMS> toEntitys(List<ParaMSDto> paraMSDto);
}
