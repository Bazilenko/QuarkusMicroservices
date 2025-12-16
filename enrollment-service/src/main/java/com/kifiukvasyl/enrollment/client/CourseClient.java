package com.kifiukvasyl.enrollment.client;

import com.kifiukvasyl.models.Course;
import io.quarkus.oidc.token.propagation.AccessToken;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

@AccessToken
@RegisterRestClient(configKey="course-api")
@Path("/courses")
public interface CourseClient {
    @GET
    @Path("/{id}")
    Course getById(@PathParam("id") int id);
}