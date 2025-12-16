package com.kifiukvasyl.model;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
public class Course extends PanacheEntity {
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
