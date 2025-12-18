package com.kifiukvasyl.resourse;

import com.kifiukvasyl.BLL.DTOs.UserConciseResponse;
import com.kifiukvasyl.BLL.DTOs.UserCreateRequest;
import com.kifiukvasyl.helpers.mapper.UserMapper;
import com.kifiukvasyl.model.Notification;
import com.kifiukvasyl.model.User;
import io.quarkus.security.Authenticated;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;


import java.util.List;
import java.util.Map;

@Path("/users")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class UserResource {

    @GET
    public List<User> getAll() {
        return User.listAll();
    }

    @GET
    @Path("all-notifications")
    public List<Notification> getAllNotifications() {
        return Notification.listAll();
    }

    @GET
    @Path("/{id}")
    public User getById(@PathParam("id") Long id) {
        return User.findById(id);
    }

    @POST
    @Transactional
    public Response create(UserCreateRequest userReq) {
        User user = new User();
        user.email = userReq.email;
        user.firstName = userReq.firstName;
        user.lastName = userReq.lastName;

        user.persist();
        return Response.status(Response.Status.CREATED).entity(user).build();
    }

    @PUT
    @Path("/{id}")
    @Transactional
    public User update(@PathParam("id") Long id, User updatedUser) {
        User entity = User.findById(id);
        if(entity == null) {
            throw new NotFoundException();
        }


        entity.email = updatedUser.email;
        entity.firstName = updatedUser.firstName;
        entity.lastName = updatedUser.lastName;

        return entity;

    }

    @DELETE
    @Path("/{id}")
    @Transactional
    public void delete(@PathParam("id") Long id) {
        User.deleteById(id);
    }
}