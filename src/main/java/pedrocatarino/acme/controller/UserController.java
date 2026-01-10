package pedrocatarino.acme.controller;

import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Response;
import pedrocatarino.acme.domain.Users;
import pedrocatarino.acme.service.UserService;

import java.util.UUID;

@Path("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }


    @GET
    public Response findAllUsers (@QueryParam("page") @DefaultValue("0") Integer page,
                                  @QueryParam("pageSize") @DefaultValue("10") Integer pageSize){
        var users = userService.findAllUsers(page,pageSize);
        return Response.ok(users).build();
    }

    @GET
    @Path("/{id}")
    public Response findUserById(@PathParam("id") UUID userId){
        return Response.ok(userService.findUserById(userId)).build();
    }

    @POST
    @Transactional
    public Response CreateUser(Users users){
        return Response.ok(userService.creatUser(users)).build();
    }

    @PUT
    @Path("/{id}")
    @Transactional
    public Response updateUser(@PathParam("id") UUID userId, Users users){
        return Response.ok(userService.updateUsers(userId,users)).build();
    }

    @DELETE
    @Path("/{id}")
    @Transactional
    public Response deleteUser (@PathParam("id") UUID userId){
        userService.deleteUser(userId);
        return Response.noContent().build();
    }

}
