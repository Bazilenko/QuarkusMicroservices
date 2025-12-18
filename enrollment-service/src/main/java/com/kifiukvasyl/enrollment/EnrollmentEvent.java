package com.kifiukvasyl.enrollment;

public class EnrollmentEvent {
    public int userId;
    public int courseId;
    public String courseTitle;


    public EnrollmentEvent() {}

    public EnrollmentEvent(int userId, int courseId, String courseTitle) {
        this.userId = userId;
        this.courseId = courseId;
        this.courseTitle = courseTitle;
    }
}
