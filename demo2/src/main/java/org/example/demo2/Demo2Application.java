package org.example.demo2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class Demo2Application {

    public static void main(String[] args) {

        SpringApplication.run(Demo2Application.class, args);
        ApplicationContext context = SpringApplication.run(Demo2Application.class, args);
        Driver driver = (Driver) context.getBean("driver");
    }

}
