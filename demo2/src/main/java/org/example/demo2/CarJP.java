package org.example.demo2;

import org.springframework.stereotype.Component;

@Component
public class CarJP implements Car {
    public void startCar(String mail){
        System.out.println("Trang thai: " + mail);
    }
}
