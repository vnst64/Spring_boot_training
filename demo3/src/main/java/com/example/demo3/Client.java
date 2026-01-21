package com.example.demo3;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Client {
    private Car car;

    @Autowired
    public void setCar(Car car) {
        this.car = car;
    }
    public void run(){
        car.run();
    }
}
