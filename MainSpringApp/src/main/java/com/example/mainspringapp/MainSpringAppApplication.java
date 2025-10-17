package com.example.mainspringapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {"com.example.mainspringapp", "com.example.reuse"})
public class MainSpringAppApplication {

    public static void main(String[] args) {
        SpringApplication.run(MainSpringAppApplication.class, args);
    }
}
