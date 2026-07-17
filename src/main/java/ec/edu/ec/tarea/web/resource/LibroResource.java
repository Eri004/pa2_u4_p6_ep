package ec.edu.ec.tarea.web.resource;

import java.util.List;

import ec.edu.ec.tarea.application.service.LibroService;
import ec.edu.ec.tarea.domain.model.Libro;
import jakarta.inject.Inject;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.core.Response;

@Path("/libros")
public class LibroResource {

    @Inject
    LibroService libroService;

    @GET
    @Path("/{id}")
    public Libro buscarPorId(@PathParam("id") Integer id) {
        return libroService.obtenerLibroPorId(id);
    }

    @GET
    @Path("/todos")
    public List<Libro> obtenerLibros() {
        return libroService.obtenerLibros();
    }

    @POST
    @Path("/guardar")
    public void guardar(Libro libro) {
        this.libroService.crearLibro(libro);
    }

    @PUT
    @Path("/actualizar/{id}")
    public Response actualizar(Libro libro, @PathParam("id") Integer id) {
        this.libroService.actualizarLibro(libro, id);
        return Response.ok("Actualizacion Completada!").build();
    }

    @DELETE
    @Path("/eliminar/{id}")
    public Response eliminar(@PathParam("id") Integer id) {
        this.libroService.eliminarLibro(id);
        return Response.ok("Eliminacion Completada!").build();
    }
}