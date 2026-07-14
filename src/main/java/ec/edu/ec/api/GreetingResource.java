package ec.edu.ec.api;

import ec.edu.ec.api.application.service.MyEntityService;
import ec.edu.ec.api.domain.model.MyEntity;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.util.List;

@Path("/hello")
public class GreetingResource {

    private final MyEntityService service;

    @Inject
    public GreetingResource(MyEntityService service) {
        this.service = service;
    }

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public String hello() {
        return "Hello from Quarkus REST";
    }

    @GET
    @Path("/entities")
    @Produces(MediaType.APPLICATION_JSON)
    public List<MyEntity> findAll() {
        return service.findAll();
    }

    @POST
    @Path("/entities")
    @Produces(MediaType.APPLICATION_JSON)
    public MyEntity create(MyEntity entity) {
        return service.save(entity);
    }
}
