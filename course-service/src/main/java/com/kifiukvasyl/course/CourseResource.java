package com.kifiukvasyl.course;


import com.kifiukvasyl.DTOs.CreateCourseRequest;
import com.kifiukvasyl.model.Course;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.SecurityContext;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.jwt.JsonWebToken;

import java.util.List;

@Path("/courses")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CourseResource {
    @GET
    @Path("/{id}")
    public Course getById(@PathParam("id") Long id) {
        Course course = Course.findById(id);
        if (course == null) {
            throw new WebApplicationException("Course not found", 404);
        }
        return course;
    }

    @GET
    public List<Course> list() {
        return Course.listAll();
    }

    @POST
    @Transactional
    public void add(CreateCourseRequest courseReq) {
        Course course = new Course();
        course.teacherId = courseReq.teacherId;
        course.price = courseReq.price;
        course.category = courseReq.category;
        course.description = courseReq.description;
        course.title = courseReq.title;
        course.persist();
    }

    @DELETE
    @Path("/{id}")
    @Transactional
    public void delete(@PathParam("id") Long id) {
        Course.deleteById(id);
    }
}