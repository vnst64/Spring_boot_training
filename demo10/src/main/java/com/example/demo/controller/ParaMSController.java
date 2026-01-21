package com.example.demo.controller;

import com.example.demo.dto.ParaMSDto;
import com.example.demo.service.ParaMSService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ParaMSController {
    // controller nhận request từ api
    // gọi đén service để xử lý nghiệp vụ
    @Autowired
    private ParaMSService paraMSService;

    //lấy danh sach
    @GetMapping("/getAll")
    List<ParaMSDto> getAll(){
        return paraMSService.findAll();
    }

    @PostMapping("/add")
    ParaMSDto add(@RequestBody ParaMSDto paraMSDto){
        return  paraMSService.add(paraMSDto);
    }

    @PutMapping("/update/{id}")
    ParaMSDto update(@RequestBody ParaMSDto paraMSDto, @PathVariable Long id){
        return  paraMSService.update(paraMSDto,id);
    }

    @DeleteMapping("/delete/{id}")
    void delete(@RequestBody ParaMSDto paraMSDto,@PathVariable Long id){

    }
}
