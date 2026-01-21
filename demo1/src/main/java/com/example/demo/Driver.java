package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Driver {
    //private CarTQ car = new CarTQ();
     // method khoi dong xe
  //  private String mail = "hello";

    private Car car;

//    public Driver(Car car) {
//        this.car = car;
//    }
    @Autowired
    public void setCar(Car car) {
        this.car = car;
    }

    public void khoiDong(String mail){
        car.startCar(mail);
    }
}
