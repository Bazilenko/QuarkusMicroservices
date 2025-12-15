package com.kifiukvasyl.enrollment;

import io.quarkus.grpc.GrpcClient;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import com.kifiukvasyl.enrollment.client.CourseClient;
import com.kifiukvasyl.enrollment.FakeEnrollmentRepository;
import com.kifiukvasyl.model.EnrollmentRequest; // Створіть цей клас
import com.kifiukvasyl.enrollment.grpc.*;// gRPC
import org.eclipse.microprofile.rest.client.inject.RestClient;
import jakarta.ws.rs.Path;

@Path("/enrollments")
public class EnrollmentResource {

    private final FakeEnrollmentRepository enrollmentRepo;
    private final CourseClient courseClient;
    private final PaymentGrpcService paymentService;


    public EnrollmentResource(
            FakeEnrollmentRepository enrollmentRepo,
            @RestClient CourseClient courseClient,
            @GrpcClient("payment") PaymentGrpcService paymentService
    ) {
        this.enrollmentRepo = enrollmentRepo;
        this.courseClient = courseClient;
        this.paymentService = paymentService;
    }

    // Створіть цей клас (можна як вкладений або в model/)
    public static class EnrollmentRequest {
        public int userId;
        public int courseId;
    }

    @POST
    @Produces(MediaType.TEXT_PLAIN)
    public Response enroll(EnrollmentRequest request) {

        com.kifiukvasyl.model.Course course;
        try {
            course = courseClient.getById(request.courseId);
            if (course == null) {
                return Response.status(404).entity("Курс не знайдено").build();
            }
        } catch (Exception e) {
            return Response.status(500).entity("Сервіс курсів недоступний: " + e.getMessage()).build();
        }


        PaymentRequest paymentReq = PaymentRequest.newBuilder()
                .setUserId(request.userId)
                .setCourseId(request.courseId)
                .build();

        PaymentStatusResponse paymentStatus;
        try {
            paymentStatus = paymentService.getPaymentStatus(paymentReq)
                    .await().indefinitely();
        } catch (Exception e) {
            return Response.status(500).entity("Сервіс оплати недоступний: " + e.getMessage()).build();
        }

        if ("PAID".equals(paymentStatus.getStatus())) {
            enrollmentRepo.save((long) request.userId, (long) request.courseId);
            return Response.ok("Успішно зараховано на курс: " + course.title).build();
        } else {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("Не вдалося зарахувати. Статус оплати: " + paymentStatus.getStatus())
                    .build();
        }
    }
}