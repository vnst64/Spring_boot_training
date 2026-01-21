package com.example.demo3;

import org.springframework.stereotype.Component;

@Component
public class CarJP implements Car {
    @Override
    public void run() {
        System.out.println("Xe Nhật Bổn nổ máy");
    }
}
