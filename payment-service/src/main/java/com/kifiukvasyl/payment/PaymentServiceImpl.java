package com.kifiukvasyl.payment;

import io.quarkus.grpc.GrpcService;
import io.smallrye.mutiny.Uni;
import jakarta.inject.Inject;

import com.kifiukvasyl.data.FakePaymentRepository;
import com.kifiukvasyl.payment.grpc.*;

@GrpcService
public class PaymentServiceImpl implements PaymentGrpcService {

    @Inject
    FakePaymentRepository repository;

    @Override
    public Uni<PaymentStatusResponse> getPaymentStatus(PaymentRequest request) {
        String status = repository.getPaymentStatus(request.getUserId(), request.getCourseId());

        return Uni.createFrom().item(
                PaymentStatusResponse.newBuilder()
                        .setStatus(status)
                        .build()
        );
    }
}