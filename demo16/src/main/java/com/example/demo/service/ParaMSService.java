package com.example.demo.service;

import com.example.demo.dto.ParaMSDto;
import com.example.demo.entity.ParaMS;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ParaMSService {
    List<ParaMS> getParaMS();

    ParaMS addParaMS(ParaMSDto  paraMSDto);

    ParaMS updateParaMS(ParaMSDto paraMSDto);

    void delete(Long id);

    Page<ParaMS> searchBySpec(ParaMSDto paraMSDto);

    Page<ParaMS> searchByNat(ParaMSDto paraMSDto);

    Page<ParaMS> searchBySP(ParaMSDto paraMSDto);
}
