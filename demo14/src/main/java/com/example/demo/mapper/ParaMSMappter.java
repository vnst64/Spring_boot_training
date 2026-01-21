package com.example.demo.mapper;

import com.example.demo.dto.request.ParaMSDtoRequest;
import com.example.demo.dto.response.ParaMSDtoResponse;
import com.example.demo.entity.ParaMS;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ParaMSMappter {

    // entity -> dto
    ParaMSDtoRequest requestToDto(ParaMS entity);

    ParaMSDtoResponse responseToDto(ParaMS entity);

    List<ParaMSDtoResponse> responseToDtos(List<ParaMS> entity);

    List<ParaMSDtoRequest> requestToDtos(List<ParaMSDtoRequest> entity);

    // dto -> entity
    ParaMS requestToEntity(ParaMSDtoRequest request);

    ParaMS responseToEntity(ParaMSDtoResponse response);

    List<ParaMS> responseToEntities(List<ParaMSDtoResponse> response);

    List<ParaMS> requestToEntities(List<ParaMSDtoRequest> request);

}
