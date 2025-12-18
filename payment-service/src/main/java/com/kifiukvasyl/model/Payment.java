package com.kifiukvasyl.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="payments")
public class Payment {
    @Id
    @GeneratedValue
    public int id;
    public int userId;
    public int courseId;
    public String status;

    public Payment(){}

    public Payment( int userId, int courseId, String status) {
        this.userId = userId;
        this.courseId = courseId;
        this.status = status;
    }
}
