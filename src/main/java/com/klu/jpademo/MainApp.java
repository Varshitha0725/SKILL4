package com.klu.jpademo;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApp {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        Student student = context.getBean(Student.class);

        System.out.println("Student Details:");
        System.out.println("ID: " + student.getId());
        System.out.println("Name: " + student.getName());
        System.out.println("Branch: " + student.getBranch());
        System.out.println("Semester: " + student.getSemester());
        System.out.println("Course: " + student.getCourse());
        System.out.println("Year: " + student.getYear());
    }
}