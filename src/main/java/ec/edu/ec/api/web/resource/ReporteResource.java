package ec.edu.ec.api.web.resource;

import java.util.List;

import ec.edu.ec.api.application.service.ReporteService;
import ec.edu.ec.api.domain.model.Reporte;
import jakarta.inject.Inject;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.core.Response;

@Path("/reportes")
public class ReporteResource {

    @Inject
    ReporteService reporteService;
    
    @GET
    @Path ("/{id}")
    public Reporte buscarPorId(@PathParam("id") Integer id) {
        return reporteService.obtenerReportePorId(id);
    }
    
    @GET
    @Path("/todos")
    public List<Reporte> obtenerReportes() {
        return reporteService.obtenerReportes();
    }

    @POST
    @Path("/guardar")
    public void guardar (Reporte reporte){
        this.reporteService.crearReporte(reporte);
    }

    @PUT
    @Path("/actualizar/{id}")
    public Response actualizar (Reporte reporte, @PathParam("id") Integer id){
        this.reporteService.actualizarReporte(reporte, id);
        return Response.ok("Actualizacion Completada!").build();
    }

    @DELETE
    @Path("/eliminar/{id}")
    public Response eliminar (@PathParam("id") Integer id){
        this.reporteService.eliminarReporte(id);
        return Response.ok("Eliminacion Completada!").build();
    }
}
