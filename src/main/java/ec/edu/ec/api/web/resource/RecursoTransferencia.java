package ec.edu.ec.api.web.resource;

import ec.edu.ec.api.application.interceptors.MedirTiempo;
import ec.edu.ec.api.application.service.TransferenciaService;
import jakarta.inject.Inject;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;


@Path("/transferencias")
public class RecursoTransferencia {

    @Inject
    private TransferenciaService transferenciaService;

    @POST
    @Path("/realizar")
    @MedirTiempo
    public String realizarTransferencia(TransferenciaResource transferencia) {
           return this.transferenciaService.realizarTransferencia
            (transferencia.getCuentaOrigen(), transferencia.getCuentaDestino(), transferencia.getMonto());
    
    }

    @POST
    @Path("/realizarReactiva")
    @MedirTiempo
    public String realizarTransferenciaReactiva(TransferenciaResource transferencia) {
           return this.transferenciaService.realizarTransferenciaReactiva
            (transferencia.getCuentaOrigen(), transferencia.getCuentaDestino(), transferencia.getMonto());
    
    }

}
