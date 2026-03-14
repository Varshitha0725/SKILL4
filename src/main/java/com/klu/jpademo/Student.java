package com.klu.jpademo;

public class Student {
    private int id;
    private String name;
    private String branch;
    private int semester;
    private String course;
    private int year;

    // Constructor
    public Student(int id, String name, String branch, int semester) {
        this.id = id;
        this.name = name;
        this.branch = branch;
        this.semester = semester;
    }

    // Getters
    public int getId() { return id; }
    public String getName() { return name; }
    public String getBranch() { return branch; }
    public int getSemester() { return semester; }
    public String getCourse() { return course; }
    public int getYear() { return year; }

    // Setters
    public void setCourse(String course) { this.course = course; }
    public void setYear(int year) { this.year = year; }
}