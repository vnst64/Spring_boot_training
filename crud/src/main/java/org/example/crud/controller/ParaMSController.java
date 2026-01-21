package org.example.crud.controller;


import org.example.crud.dto.ParaMSDto;
import org.example.crud.entity.ParaMS;
import org.example.crud.service.ParaMSService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api")
public class ParaMSController {
    @Autowired
    private ParaMSService paraMSService;

    @GetMapping("/get")
    List<ParaMS> getList(){
        return paraMSService.getList();
    }

    @PostMapping("/add")
    ParaMSDto add(@RequestBody ParaMSDto paraMSDto){
        return paraMSService.addPara(paraMSDto);
    }

    @PutMapping("/{id}")
    ParaMSDto update(@PathVariable("id") Long id, @RequestBody ParaMSDto paraMSDto){
        return paraMSService.updatePara(id,paraMSDto);
    }

    @DeleteMapping("/delete/{id}")
    void delete(@PathVariable("id") Long id){
        paraMSService.deletePara(id);
    }

}
