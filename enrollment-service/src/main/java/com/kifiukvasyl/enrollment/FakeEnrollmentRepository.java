package com.kifiukvasyl.enrollment.enrollment;

import com.kifiukvasyl.enrollment.model.Enrollment;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@ApplicationScoped
public class FakeEnrollmentRepository {

    private final AtomicLong idCounter = new AtomicLong(0);
    private final List<Enrollment> enrollments = new CopyOnWriteArrayList<>();

    public Enrollment save(Long userId, Long courseId) {
        Long newId = idCounter.incrementAndGet();
        Enrollment enrollment = new Enrollment(newId,userId, courseId);
        enrollments.add(enrollment);
        System.out.println("Enrolled user " + userId + " to course " + courseId);
        return enrollment;
    }

    public List<Enrollment> findByUserId(int userId) {
        return enrollments.stream()
                .filter(e -> e.userId == userId)
                .collect(Collectors.toList());
    }
}