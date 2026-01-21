package com.example.demo3;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.sql.Driver;

@SpringBootApplication
public class Demo3Application {

	public static void main(String[] args) {
		System.out.println("Hello World");
		ApplicationContext context = SpringApplication.run(Demo3Application.class, args);
//		Client client = context.getBean(Client.class);
//		client.run();
		CarJP carJP = context.getBean(CarJP.class);
		carJP.run();
	}

}
