package com.kifiukvasyl.models;

public class Progress {
    public Long id;
    public Long enrollmentId;
    public Long lessonId;
    public boolean isCompleted;

    public Progress(Long id, Long enrollmentId, Long lessonId, boolean isCompleted) {
        this.id = id;
        this.enrollmentId = enrollmentId;
        this.lessonId = lessonId;
        this.isCompleted = isCompleted;
    }
}
