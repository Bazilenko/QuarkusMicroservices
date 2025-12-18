package com.kifiukvasyl.enrollment;

import com.kifiukvasyl.models.Enrollment;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;

@ApplicationScoped
public class EnrollmentRepository implements PanacheRepository<Enrollment> {


    public List<Enrollment> findByUserId(Long userId) {
        return list("userId", userId);
    }
}
