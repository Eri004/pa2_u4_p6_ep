package ec.edu.ec.api.application.service;

import java.math.BigDecimal;

import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class TransferenciaService {
    @Inject
    private CuentaBancariaService cuentaBancariaService;
    @Inject
    private MailService mailService;
    @Inject
    private AuditoriaService auditoriaService;
    
    public String realizarTransferencia(String cuentaOrigen, String cuentaDestino, BigDecimal monto   ) {
        
        System.out.println("Hilo:"+ Thread.currentThread().threadId());


        BigDecimal saldoDestino = this.cuentaBancariaService.agregaMonto(cuentaDestino, monto);
        BigDecimal saldoOrigen = this.cuentaBancariaService.restaMonto(cuentaOrigen, monto);


        this.mailService.enviarMail("Miguel", "Transferencia realizada", "Se ha realizado una transferencia de " + monto + " desde la cuenta " + cuentaOrigen + " a la cuenta " + cuentaDestino);
        this.auditoriaService.auditar("Auditado");
        String mensaje = "Se realizado, su saldo destino es: " + saldoDestino;

        
        return mensaje;

    }

    public String realizarTransferenciaReactiva(String cuentaOrigen, String cuentaDestino, BigDecimal monto   ) {
        
        Uni<BigDecimal> saldoDestino = this.cuentaBancariaService.agregaMontoPromesa(cuentaDestino, monto);
        Uni<BigDecimal> saldoOrigen= this.cuentaBancariaService.restaMontoPromesa(cuentaOrigen, monto);

        this.mailService.enviarMail("Miguel", "Transferencia realizada", "Se ha realizado una transferencia de " + monto + " desde la cuenta " + cuentaOrigen + " a la cuenta " + cuentaDestino);
        this.auditoriaService.auditar("Auditado");

       
        String mensajeFinal = Uni.combine().all().unis(saldoDestino, saldoOrigen).asTuple().map(result -> {
            String mensaje = "Transferencia realizada con exito, su nuevo saldo destino es: "
        + result.getItem1() + " y su saldo origen es: " + result.getItem2();
        System.out.println(mensaje);
            return mensaje;
        }).toString();


        

        
        return mensajeFinal;
        
    }
      
}
