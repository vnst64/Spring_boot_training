package com.example.demo;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class CarTQ implements Car{
    @Override
    public void startCar(String mail){
        System.out.println("Trang thai: " + mail);
    }
}
