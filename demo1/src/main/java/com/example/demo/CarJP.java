package com.example.demo;

import org.springframework.stereotype.Component;

@Component
public class CarJP implements Car {
    @Override
    public void startCar(String mail){
        System.out.println("Trang thai: " + mail);
    }
}
