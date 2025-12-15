package com.kifiukvasyl.data;

import com.kifiukvasyl.model.Payment;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@ApplicationScoped
public class FakePaymentRepository {
    private final List<Payment> payments = new CopyOnWriteArrayList<>();

    public FakePaymentRepository() {
        payments.add(new Payment(1L, 1L,  "PAID"));
        payments.add(new Payment(1L, 2L,  "PAID"));
        payments.add(new Payment(2L, 1L,  "PENDING"));
    }

    public String getPaymentStatus(int userId, int courseId) {
        return payments.stream()
                .filter(p -> p.userId == userId && p.courseId == courseId)
                .findFirst()
                .map(p -> p.status)
                .orElse("NOT_FOUND");
    }
}

