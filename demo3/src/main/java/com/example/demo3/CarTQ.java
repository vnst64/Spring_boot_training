package com.example.demo3;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class CarTQ implements Car {
    @Override
    public void run() {
        System.out.println("Xe TQ nổ máy");
    }
}
