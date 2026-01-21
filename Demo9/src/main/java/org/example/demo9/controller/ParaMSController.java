package org.example.demo9.controller;

import org.example.demo9.dto.ParaMSDto;
import org.example.demo9.entity.ParaMS;
import org.example.demo9.service.ParaMSSerivce;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ParaMSController {
    @Autowired
    private ParaMSSerivce paraMSSerivce;

    @GetMapping("/getAll")
    List<ParaMS> getAll() {
        return paraMSSerivce.getAll();
    }

    @PostMapping("/add")
    ParaMSDto  add(@RequestBody ParaMSDto paraMSDto) {
        return  paraMSSerivce.add(paraMSDto);
    }
}
