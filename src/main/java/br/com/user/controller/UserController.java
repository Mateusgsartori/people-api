package br.com.user.controller;

import br.com.user.domain.Users;
import br.com.user.service.UserService;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Response;

import java.util.UUID;

@Path("/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }


    @GET
    public Response findAll(@QueryParam("page") @DefaultValue("0") Integer page,
                            @QueryParam("size") @DefaultValue("10") Integer size) {
        var users = service.findAll(page, size);
        return Response.ok(users).build();
    }

    @GET
    @Path("/{id}")
    public Response findById(@PathParam("id") UUID id) {
        return Response.ok(service.findById(id)).build();
    }

    @POST
    @Transactional
    public Response createUser(Users user) {
        return Response.ok(service.createUser(user)).build();
    }

    @PUT
    @Path("/{id}")
    @Transactional
    public Response updateUser(@PathParam("id") UUID id,
                               Users user) {

        return Response.ok(service.updateUser(id, user)).build();

    }

    @DELETE
    @Path("/{id}")
    @Transactional
    public Response deleteUser(@PathParam("id") UUID id) {
        service.deleteUser(id);
        return Response.noContent().build();
    }

}
