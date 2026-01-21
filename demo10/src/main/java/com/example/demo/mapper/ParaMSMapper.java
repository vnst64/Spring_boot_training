package com.example.demo.mapper;

import com.example.demo.dto.ParaMSDto;
import com.example.demo.entity.ParaMS;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ParaMSMapper {
    // List<Dto> -> List<Entity>
    List<ParaMS> toListEntity(List<ParaMSDto> paraMSDto);

    //List<Entity> -> List<Dto>
    List<ParaMSDto> toListDto(List<ParaMS> paraMS);

    //dto -> entity
    // method có kiểu trả về là Entity, truyền vào dto
    ParaMS toEntity(ParaMSDto dto);

    //entity > dto
    ParaMSDto toDto(ParaMS entity);
}
