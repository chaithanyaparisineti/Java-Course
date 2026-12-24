package com.example.SpringBootInterfacedemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.SpringBootInterfacedemo.service.StudentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;


@SpringBootApplication
public class SpringBootInterfacedemoApplication
        implements CommandLineRunner {

    @Autowired
    private StudentService studentService;

    public static void main(String[] args) {

        SpringApplication.run(SpringBootInterfacedemoApplication.class, args);
    }

    @Override
    public void run(String... args) {

        studentService.displayDetails();

    }
}