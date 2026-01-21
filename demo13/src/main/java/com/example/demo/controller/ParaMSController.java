package com.example.demo.controller;

import com.example.demo.dto.ParaMSDto;
import com.example.demo.entity.ParaMS;
import com.example.demo.service.ParaMSService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ParaMSController {
    @Autowired
    private ParaMSService paraMSService;

    @GetMapping("/getAll")
    List<ParaMSDto> getAll(){
        return paraMSService.getAllParaMS();
    }

    @PostMapping("/add")
    ParaMSDto add(@RequestBody ParaMSDto paraMSDto){
        return  paraMSService.addParaMS(paraMSDto);
    }

    @PutMapping("update/{id}")
    ParaMSDto update(@PathVariable Long id,@RequestBody ParaMSDto paraMSDto){
        return paraMSService.updateParaMS(id,paraMSDto);
    }

    @DeleteMapping("delete/{id}")
    void delete(@PathVariable Long id){
        paraMSService.deleteParaMS(id);
    }

    @PostMapping("/search")
    Page<ParaMS> searchBySpec(@RequestBody(required = false) ParaMSDto paraMSDto, Pageable pageable) {
        return paraMSService.searchBySpec(paraMSDto,pageable);
    }

    @PostMapping("/searchNativeQuery")
    Page<ParaMS> searchByNav(@RequestBody(required = false) ParaMS paraMS, Pageable pageable) {
        return paraMSService.searchByNav(paraMS,pageable);
    }

}
