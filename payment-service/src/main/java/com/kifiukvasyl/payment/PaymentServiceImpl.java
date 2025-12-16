package com.kifiukvasyl.payment;

import com.kifiukvasyl.data.PaymentRepository;
import io.quarkus.grpc.GrpcService;
import io.smallrye.common.annotation.Blocking;
import io.smallrye.mutiny.Uni;
import jakarta.inject.Inject;

import com.kifiukvasyl.model.Payment;
import com.kifiukvasyl.payment.grpc.*;
import jakarta.transaction.Transactional;

@GrpcService
public class PaymentServiceImpl implements PaymentGrpcService {

    @Inject
    PaymentRepository repository;

    @Transactional
    public void processPayment(int userId, int courseId) {
        com.kifiukvasyl.model.Payment payment = new com.kifiukvasyl.model.Payment();
        payment.userId = userId;
        payment.courseId = courseId;
        payment.status = "PAID";

        repository.persist(payment);
    }

    @Override
    @Blocking
    @Transactional
    public Uni<PaymentStatusResponse> getPaymentStatus(PaymentRequest request) {


        Payment payment = new Payment();
        payment.userId = request.getUserId();
        payment.courseId = request.getCourseId();


        payment.status = "PAID";


        repository.persist(payment);


        PaymentStatusResponse response = PaymentStatusResponse.newBuilder()
                .setStatus(payment.status)
                .build();

        return Uni.createFrom().item(response);
    }
}