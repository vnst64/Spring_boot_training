package com.example.demo;

import org.springframework.stereotype.Component;

@Component
public class CarTQ implements Car{
    public void startCar(String mail){
        System.out.println("Trang thai: " + mail);
    }
}
