package com.example.demo.service;

import com.example.demo.dto.ParaDto;
import com.example.demo.entity.ParaMS;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ParaService {

    List<ParaMS> getAll();

    ParaMS add(ParaDto paraDto);

    ParaMS update(ParaDto paraDto);

    void delete(ParaDto paraDto);

    Page<ParaMS> searchBySpec(ParaDto paraDto);

    // native query + entityManger + paging
    Page<ParaMS> searchByNat(ParaDto paraDto);

    Page<ParaMS> searchBySP(ParaDto paraDto);
}
