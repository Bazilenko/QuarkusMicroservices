package com.kifiukvasyl.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDate;
@Entity
@Table(name="enrollments")
public class Enrollment {
    @Id
    @GeneratedValue
    public int id;
    public int userId;
    public int courseId;
    public LocalDate enrolledAt;

    public Enrollment(int id,int userId, int courseId) {
        this.id = id;
        this.userId = userId;
        this.courseId = courseId;
        enrolledAt = LocalDate.now();
    }
    public Enrollment(){

    }
}
