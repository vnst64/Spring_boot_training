package com.example.demo.controller;

import com.example.demo.dto.request.ParaMSDtoRequest;
import com.example.demo.dto.response.ParaMSDtoResponse;
import com.example.demo.entity.ParaMS;
import com.example.demo.service.ParaMSService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ParaMSController {
    @Autowired
    private ParaMSService paraMSService;

    @GetMapping("/getAll")
    List<ParaMSDtoResponse> getAll(){
        return paraMSService.getAll();
    }

    @PostMapping("/add")
    ParaMSDtoResponse add(@RequestBody ParaMSDtoRequest paraMSDtoRequest){
        return paraMSService.add(paraMSDtoRequest);
    }

    @PutMapping("/update/{id}")
    ParaMSDtoResponse update(@PathVariable Long id,@RequestBody ParaMSDtoRequest paraMSDtoRequest){
        return paraMSService.update(id, paraMSDtoRequest);
    }

    @PostMapping("/search")
    Page<ParaMS> searchBySpecification(@RequestBody ParaMSDtoRequest paraMSDtoRequest){
        return paraMSService.search(paraMSDtoRequest);
    }

    @PostMapping("/navtiveQuerySearch")
    Page<ParaMS> navtiveQuerySearch(@RequestBody ParaMSDtoRequest paraMSDtoRequest){
        return paraMSService.nativeQuery(paraMSDtoRequest);
    }

}
