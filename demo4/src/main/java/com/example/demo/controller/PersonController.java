package com.example.demo.controller;

import com.example.demo.dto.request.PersonRequestDto;
import com.example.demo.entity.Person;
import com.example.demo.service.PersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/person")
public class PersonController {
    //nhan request tu client roi goi den service de xu ly du lieu
    @Autowired
    private PersonService personService;

    @PostMapping("/add")
    // tao 1 method de them person
    // goi den dto de lay du lieu
        // thuong di du lieu dc request se do nguoi dung nhap phia fe va map vao thong qua @Requestbody
    Person addPerson(@RequestBody PersonRequestDto personRequestDto){
        // controller là nơi nhận request nên có @RequestBody
        return personService.addPerson(personRequestDto);
    }

    @GetMapping
    List<Person> getPerson(){
        return personService.getPersonList();
    }

    @GetMapping("/{personId}")
    Person getPersonById(@PathVariable Long personId){
        return personService.getPersonById(personId);
    }

    @DeleteMapping("/delete/{personId}")
    void deletePersonById(@PathVariable Long personId){
        personService.deletePersonById(personId);
    }

    @PutMapping("/update/{personId}")
    Person updatePerson(@RequestBody PersonRequestDto personRequestDto,@PathVariable Long personId){
        return personService.updatePerson(personRequestDto,personId);
    }
}
