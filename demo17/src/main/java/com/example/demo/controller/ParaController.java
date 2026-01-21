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

    @PostMapping("/add")
    ParaMS add(@RequestBody ParaDto paraDto){
        return paraService.add(paraDto);
    }

    @PutMapping("/update")
    ParaMS update(@RequestBody ParaDto paraDto){
        return paraService.update(paraDto);
    }

    @DeleteMapping("/delete")
    void delete(@RequestBody ParaDto paraDto){
        paraService.delete(paraDto);
    }

    @PostMapping("/searchBySpec")
    Page<ParaMS> searchBySpec(@RequestBody ParaDto paraDto){
        return paraService.searchBySpec(paraDto);
    }

    @PostMapping("/searchByNat")
    Page<ParaMS> searchByNat(@RequestBody ParaDto paraDto){
        return paraService.searchByNat(paraDto);
    }

    @PostMapping("/searchBySP")
    Page<ParaMS> searchBySP(@RequestBody ParaDto paraDto){
        return paraService.searchBySP(paraDto);
    }


}
