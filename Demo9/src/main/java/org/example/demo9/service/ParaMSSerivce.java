package org.example.demo9.service;

import org.example.demo9.dto.ParaMSDto;
import org.example.demo9.entity.ParaMS;
import org.example.demo9.mapper.ParaMapper;
import org.example.demo9.repository.ParaMSRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public class ParaMSSerivce {
    @Autowired
    private ParaMSRepository paraRepository;
    @Autowired
    private ParaMapper  paraMapper;

    public List<ParaMS> getAll() {
        return paraRepository.findAll();
    }

    public ParaMSDto add(ParaMSDto paraMSDto) {
        if(paraRepository.existsByMsgStandard(paraMSDto.getMsgStandard()) != false){
            throw new RuntimeException("Standard existed");
        }
        // khai báo 1 đối tượng là đối tượng chuyển từ dto -> entity
        ParaMS paraMS = paraMapper.toEntity(paraMSDto);

        // lưu entity vào db
        ParaMS saved =  paraRepository.save(paraMS);

        // chuyển lại dto và hiển thị
        return paraMapper.toDto(saved);
    }
}
