package com.example.demo.service;

import com.example.demo.dto.ParaMSDto;
import com.example.demo.entity.ParaMS;
import com.example.demo.repository.ParaMSRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public interface ParaMSService {
    List<ParaMSDto> getAllParaMS();

    ParaMSDto addParaMS(ParaMSDto paraMSDto);

    ParaMSDto updateParaMS(Long id,ParaMSDto paraMSDto);

    void deleteParaMS(Long id);


    Page<ParaMS> searchBySpec(ParaMSDto paraMSDto, Pageable pageable);

    Page<ParaMS> searchByNav(ParaMS paraMS, Pageable pageable);
}
