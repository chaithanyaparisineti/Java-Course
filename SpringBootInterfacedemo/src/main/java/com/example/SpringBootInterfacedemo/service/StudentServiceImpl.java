package com.example.SpringBootInterfacedemo.service;

import org.springframework.stereotype.Service;

@Service
public class StudentServiceImpl implements StudentService {

    @Override
    public void displayDetails() {

        System.out.println("****Student Details*****");
        System.out.println("Name: Chaithanya");
        System.out.println("Age: 22");
        System.out.println("Course: Java Full Stack");
        System.out.println("College: Vcube");

    }
}