package com.example.demo.controller;

import com.example.demo.dto.NativeQueySearch;
import com.example.demo.dto.ParaMSDto;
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
    List<ParaMSDto>  getAll(){
        return paraMSService.getALl();
    }

    @PostMapping("/add")
    ParaMSDto add(@RequestBody ParaMSDto paraMSDto){
        return paraMSService.add(paraMSDto);
    }

    @PutMapping("/update/{id}")
    ParaMSDto update(@PathVariable Long id,@RequestBody ParaMSDto paraMSDto){
        return paraMSService.update(id, paraMSDto);
    }

    @DeleteMapping("/delete/{id}")
    void delete(@PathVariable Long id){
        paraMSService.deleteById(id);
    }

    @PostMapping("/search")
    Page<ParaMSDto> search(@RequestBody ParaMSDto paraMSDto,Pageable pageable){
        return paraMSService.searchBySpec(paraMSDto,0,10);
    }

    @PostMapping("/getAllByNativeQuery")
    public Page<NativeQueySearch> nativeQueySearchPage(@RequestBody NativeQueySearch nativeQueySearch){
        return paraMSService.searchByNativeQuery(nativeQueySearch);
    }

}
