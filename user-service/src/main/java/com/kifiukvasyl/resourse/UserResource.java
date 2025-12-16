package com.kifiukvasyl.resourse;

import com.kifiukvasyl.BLL.DTOs.UserConciseResponse;
import com.kifiukvasyl.helpers.mapper.UserMapper;
import com.kifiukvasyl.model.User;
import io.quarkus.security.Authenticated;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import com.kifiukvasyl.database.UserFakeRepo;

import java.util.Map;

@Authenticated
@Path("/users")
@Produces(MediaType.APPLICATION_JSON)
public class UserResource {

    private final UserFakeRepo repository;

    public UserResource(UserFakeRepo repository) {
        this.repository = repository;
    }
    @Inject
    UserMapper mapper;

    @GET
    @Path("/{id}")
    public UserConciseResponse getById(@PathParam("id") int id) {
        User user = repository.getById(id);
        if(user == null)
            System.out.println("User not found!");
        return mapper.toDto(user);
    }
}