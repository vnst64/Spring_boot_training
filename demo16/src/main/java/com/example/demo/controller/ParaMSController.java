package com.example.demo.controller;

import com.example.demo.dto.ParaMSDto;
import com.example.demo.entity.ParaMS;
import com.example.demo.service.ParaMSService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@Transactional
public class ParaMSController {
    @Autowired
    private ParaMSService paraMSService;

    @GetMapping("/getAll")
    public List<ParaMS> getAll(){
        return paraMSService.getParaMS();
    }

    @PostMapping("/add")
    public ParaMS addParaMS(@RequestBody ParaMSDto paraMSDto){
        return paraMSService.addParaMS(paraMSDto);
    }

    @PutMapping("/update")
    public ParaMS updateParaMS(@RequestBody ParaMSDto paraMSDto){
        return paraMSService.updateParaMS(paraMSDto);
    }

    @DeleteMapping("/delete/{id}")
    void deleteParaMS(@PathVariable Long id){
        paraMSService.delete(id);
    }

    @PostMapping("/searchBySpec")
    Page<ParaMS> seatchBySpec(@RequestBody ParaMSDto paraMSDto){
        return paraMSService.searchBySpec(paraMSDto);
    }

    @PostMapping("/searchByNat")
    Page<ParaMS> seatchByNat(@RequestBody ParaMSDto paraMSDto){
        return paraMSService.searchByNat(paraMSDto);
    }

    @PostMapping("/searchBySP")
    Page<ParaMS> seatchBySP(@RequestBody ParaMSDto paraMSDto){
        return paraMSService.searchBySP(paraMSDto);
    }
}
