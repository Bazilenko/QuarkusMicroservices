package com.kifiukvasyl.course;

import com.kifiukvasyl.data.CourseInMemoryRepository;
import com.kifiukvasyl.model.Course;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.util.List;

@Path("/courses")
@Produces(MediaType.APPLICATION_JSON)
public class CourseResource {

    private final CourseInMemoryRepository repository;

    // Ін'єкція залежностей через конструктор (Listing 4.7)
    public CourseResource(CourseInMemoryRepository repository) {
        this.repository = repository;
    }

    @GET
    public List<Course> getAll() {
        return repository.findAll();
    }

    @GET
    @Path("/{id}")
    public Course getById(@PathParam("id") int id) {
        return repository.findById(id);
    }
}