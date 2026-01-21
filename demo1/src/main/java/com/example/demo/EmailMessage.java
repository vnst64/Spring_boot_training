package com.example.demo;

import org.springframework.stereotype.Component;

@Component
public class EmailMessage implements SendMess {
    @Override
    public void sendMessage(String message){

        System.out.println("Send email: " + message);

    }
}
