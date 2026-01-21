package com.example.demo.controller;

import com.example.demo.service.PersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PersonController {
    // controller nhan request tu api
    // goi den bang trong service tuong ung de xu ly nghiep vu
    @Autowired
    private PersonService userService;
}
