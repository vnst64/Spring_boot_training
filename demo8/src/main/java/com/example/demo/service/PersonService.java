package com.example.demo.service;

import com.example.demo.entity.Person;
import com.example.demo.repository.PersonRepository;
import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

@Service
public class PersonService {
    // serice goi den repo de lay du lieu va xu ly nghiep vu
    @Autowired
    private PersonRepository personRepository;

    public Person createUser(@RequestBody Person person){

    }

}
