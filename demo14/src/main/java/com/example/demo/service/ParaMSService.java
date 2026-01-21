package com.example.demo.service;

import com.example.demo.dto.request.ParaMSDtoRequest;
import com.example.demo.dto.response.ParaMSDtoResponse;
import com.example.demo.entity.ParaMS;
import org.springframework.data.domain.Page;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ParaMSService {
    List<ParaMSDtoResponse> getAll();

    ParaMSDtoResponse add(ParaMSDtoRequest paraMSDtoRequest);

    ParaMSDtoResponse update(Long id,ParaMSDtoRequest paraMSDtoRequest);

    Page<ParaMS> search(ParaMSDtoRequest paraMSDtoRequest);

    Page<ParaMS> nativeQuery(ParaMSDtoRequest paraMSDtoRequest);
}
