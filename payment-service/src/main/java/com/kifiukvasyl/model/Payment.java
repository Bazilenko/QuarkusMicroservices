package com.kifiukvasyl.model;

public class Payment {
    public Long id;
    public Long userId;
    public Long courseId;
    public String status;

    public Payment( Long userId, Long courseId, String status) {
        this.userId = userId;
        this.courseId = courseId;
        this.status = status;
    }
}
