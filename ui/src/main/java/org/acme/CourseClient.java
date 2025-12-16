package org.acme;


import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;
import  io.quarkus.oidc.token.propagation.common.AccessToken;
import java.util.List;

@RegisterRestClient
@AccessToken
@Path("/courses")
public interface CourseClient {

    @GET
    List<Course> getAll();
}