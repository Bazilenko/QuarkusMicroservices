package com.kifiukvasyl.DTOs;

public class CreateCourseRequest {
    public String title;
    public String description;
    public String category;
    public Long teacherId;
    public double price;

    public CreateCourseRequest(String title, String description, String category, Long teacherId, double price) {
        this.title = title;
        this.description = description;
        this.category = category;
        this.teacherId = teacherId;
        this.price = price;
    }
}
