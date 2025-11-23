package com.kifiukvasyl.Course.data;

import com.kifiukvasyl.Course.model.Course;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

@ApplicationScoped
public class CourseInMemoryRepository {
    private final AtomicLong idCounter = new AtomicLong(0);
    private final List<Course> courses = new CopyOnWriteArrayList<>();

    public CourseInMemoryRepository() {
        this.save(new Course( "Quarkus in Action", "Learn from scratch", "Programming",1L, 100.00));
        this.save(new Course( "Modern Java", "Java from scratch", "Programming", 2L,50.00));
    }

    public List<Course> findAll() {
        return Collections.unmodifiableList(courses);
    }

    public Course findById(int id) {
        return courses.stream()
                .filter(c -> c.id == id)
                .findFirst()
                .orElse(null);
    }

    public Course save(Course course) {
        course.id = idCounter.incrementAndGet();
        courses.add(course);
        return course;
    }
}
