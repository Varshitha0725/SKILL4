package com.klu.jpademo;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public Student student() {
        Student student = new Student(101, "Varshitha", "Computer Science", 3);
        student.setCourse("Spring Framework");
        student.setYear(4);
        return student;
    }
}