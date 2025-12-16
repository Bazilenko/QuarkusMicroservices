package com.kifiukvasyl.course;

import com.kifiukvasyl.data.FakeCourseRepository;
import com.kifiukvasyl.model.Course;
import io.quarkus.security.Authenticated;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.SecurityContext;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.jwt.JsonWebToken;

import java.util.List;

@Authenticated
@Path("/courses")
@Produces(MediaType.APPLICATION_JSON)
public class CourseResource {

    private final FakeCourseRepository repository;


    public CourseResource(FakeCourseRepository repository) {
        this.repository = repository;
    }

    @GET
    public List<Course> getAll() {
        return repository.findAll();
    }

    @GET
    @Path("/{id}")
    public Response getById(@PathParam("id") int id) {
        Course course =  repository.findById(id);
        if(course == null) {
            return Response
                    .status(Response.Status.NOT_FOUND)
                    .entity("Course with id " + id + " not found!")
                    .build();
        }
        return Response.ok(course).build();
    }

    @Inject
    JsonWebToken jwt;

    @GET
    @Path("/who")
    public String who() {
        return jwt.getName();
    }
}