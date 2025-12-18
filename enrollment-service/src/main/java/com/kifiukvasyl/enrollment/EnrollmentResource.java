package com.kifiukvasyl.enrollment;

import com.kifiukvasyl.DTOs.EnrollmentRequest;
import com.kifiukvasyl.enrollment.client.CourseClient;
import com.kifiukvasyl.enrollment.grpc.PaymentGrpcService;
import com.kifiukvasyl.enrollment.grpc.PaymentRequest;
import com.kifiukvasyl.enrollment.grpc.PaymentStatusResponse;
import com.kifiukvasyl.models.Course;
import com.kifiukvasyl.models.Enrollment;
import io.quarkus.grpc.GrpcClient;
import io.smallrye.common.annotation.Blocking;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.reactive.messaging.Channel;
import org.eclipse.microprofile.reactive.messaging.Emitter;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import java.util.List;

@Path("/enrollments")
public class EnrollmentResource {


    @Inject
    EnrollmentRepository repository;


    @Inject
    @RestClient
    CourseClient courseClient;

    @Inject
    @Channel("enrollment-success")
    Emitter<EnrollmentEvent> enrollmentEmitter;


    @GrpcClient("payment")
    PaymentGrpcService paymentService;

    @GET
    public List<Enrollment> getAll() {
        return repository.listAll();
    }

    @PUT
    @Path("/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Transactional
    public Response update(@PathParam("id") Long id, EnrollmentRequest request) {

        Enrollment entity = repository.findById(id);

        if (entity == null) {
            return Response.status(Response.Status.NOT_FOUND).entity("Запис не знайдено").build();
        }


        entity.userId = request.userId;
        entity.courseId = request.courseId;



        return Response.ok(entity).build();
    }


    @DELETE
    @Path("/{id}")
    @Transactional
    public Response delete(@PathParam("id") Long id) {

        boolean deleted = repository.deleteById(id);

        if (deleted) {
            return Response.noContent().build();
        } else {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.TEXT_PLAIN)
    @Blocking
    @Transactional
    public Response enroll(EnrollmentRequest request) {

        Course course;
        try {
            course = courseClient.getById(request.courseId);
            if (course == null) {
                return Response.status(404).entity("Курс не знайдено").build();
            }
        } catch (Exception e) {
            return Response.status(500).entity("Помилка Course Service: " + e.getMessage()).build();
        }


        PaymentStatusResponse paymentStatus;
        try {
            PaymentRequest paymentReq = PaymentRequest.newBuilder()
                    .setUserId(request.userId)
                    .setCourseId(request.courseId)
                    .build();


            paymentStatus = paymentService.getPaymentStatus(paymentReq)
                    .await().indefinitely();

        } catch (Exception e) {
            return Response.status(500).entity("Помилка Payment Service: " + e.getMessage()).build();
        }


        if ("PAID".equals(paymentStatus.getStatus())) {


            Enrollment enrollment = new Enrollment();
            enrollment.userId = request.userId;
            enrollment.courseId = request.courseId;
            repository.persist(enrollment);


            EnrollmentEvent event = new EnrollmentEvent(
                    request.userId,
                    request.courseId,
                    course.title
            );


            enrollmentEmitter.send(event);

            return Response.ok("Успішно зараховано на курс: " + course.title).build();
        } else {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("Оплата не пройшла. Статус: " + paymentStatus.getStatus())
                    .build();
        }


    }
}