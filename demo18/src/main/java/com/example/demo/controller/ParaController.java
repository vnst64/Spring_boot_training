package com.example.demo.controller;

import com.example.demo.dto.ParaDto;
import com.example.demo.entity.ParaMS;
import com.example.demo.service.ParaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ParaController {
    @Autowired
    private ParaService paraService;

    @GetMapping("/getAll")
    public List<ParaMS> getAll(){
        return paraService.getAll();
    }

    @PostMapping("/searchbySpec")
    public Page<ParaMS> searchbySpec(@RequestBody ParaDto paraDto){
        return  paraService.searchbySpec(paraDto);
    }

    @PostMapping("/searchbyNat")
    public Page<ParaMS> searchbyNat(@RequestBody ParaDto paraDto){
        return  paraService.searchbyNat(paraDto);
    }

    @PostMapping("/add")
    public ParaMS add(@RequestBody ParaDto paraDto){
        return paraService.add(paraDto);
    }

    @PostMapping("/update")
    public ParaMS update(@RequestBody ParaDto paraDto){
        return paraService.update(paraDto);
    }

    @DeleteMapping("/delete")
    void delete(@RequestBody ParaDto paraDto){
        paraService.delete(paraDto);
    }

}
