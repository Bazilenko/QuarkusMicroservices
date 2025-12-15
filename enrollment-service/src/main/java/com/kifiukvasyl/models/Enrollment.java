package com.kifiukvasyl.models;

import java.time.LocalDate;

public class Enrollment {
    public Long id;
    public Long userId;
    public Long courseId;
    public LocalDate enrolledAt;

    public Enrollment(Long id,Long userId, long courseId) {
        this.id = id;
        this.userId = userId;
        this.courseId = courseId;
        enrolledAt = LocalDate.now();
    }
}
