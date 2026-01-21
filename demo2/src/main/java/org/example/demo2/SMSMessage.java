package org.example.demo2;

public class SMSMessage implements SendMess{
    public void sendMessage(String message){
        System.out.println("Sending SMSmessage: " + message);
    }


}
