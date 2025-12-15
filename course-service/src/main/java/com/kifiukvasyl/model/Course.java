package com.kifiukvasyl.model;

public class Course {
    public Long id;
    public String title;
    public String description;
    public String category;
    public Long teacherId;
    public double price;

    public Course(){}

    public Course( String title, String description, String category, Long teacherId, double price) {
        this.title = title;
        this.description = description;
        this.category = category;
        this.teacherId = teacherId;
        this.price = price;
    }
}
