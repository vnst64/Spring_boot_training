package com.example.demo.controller;

import com.example.demo.dto.ParaMSDto;
import com.example.demo.entity.ParaMS;
import com.example.demo.service.ParaMSService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Transactional
public class ParaMSController {
    @Autowired
    private ParaMSService paraMSService;

    @GetMapping("/getAll")
    List<ParaMS> paraMSList(){
        return paraMSService.paraMSList();
    }

    @PostMapping("/add")
    ParaMS addParaMS(@RequestBody ParaMSDto paraMSDto){
        return paraMSService.addParaMS(paraMSDto);
    }

    @PutMapping("/update")
    ParaMS updateParaMS(@RequestBody ParaMSDto paraMSDto){
        return paraMSService.updateParaMS(paraMSDto);
    }

    @DeleteMapping("/delete")
    void deleteParaMSById(@RequestBody ParaMSDto paraMSDto){
        paraMSService.deleteParaMSById(paraMSDto);
    }

    @PostMapping("/searchBySpec")
    Page<ParaMS> searchParaMSBySpec(@RequestBody ParaMSDto paraMSDto){
        return paraMSService.searchBySpec(paraMSDto);
    }

    @PostMapping("/searchByNat")
    Page<ParaMS> searchParaMSByNat(@RequestBody ParaMSDto paraMSDto){
        return paraMSService.searchByNat(paraMSDto);
    }

    @PostMapping("/searchBySP")
    Page<ParaMS> searchParaMSBySP(@RequestBody ParaMSDto paraMSDto){
        return paraMSService.searchBySP(paraMSDto);
    }
}
