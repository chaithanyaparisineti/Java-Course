
package com.spring;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

    public static void main(String[] args) {

        // Create Spring Container
        ClassPathXmlApplicationContext context =
                new ClassPathXmlApplicationContext("applicationContext.xml");

        // Get Student Bean
        Student student = context.getBean("student", Student.class);

        // Display Student Details
        System.out.println("Student Details");
        System.out.println("-------------------");

        student.display();

        // Close Spring Container
        context.close();
    }
}
