package org.acme;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import java.util.List;

@Path("/courses")
public class UiCourseResource {

    @Inject
    @RestClient
    CourseClient courseClient;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Course> courses() {
        return courseClient.getAll();
    }
}