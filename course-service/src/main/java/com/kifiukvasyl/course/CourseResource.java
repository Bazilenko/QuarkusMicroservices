package com.kifiukvasyl.course;

import com.kifiukvasyl.data.FakeCourseRepository;
import com.kifiukvasyl.model.Course;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;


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
}