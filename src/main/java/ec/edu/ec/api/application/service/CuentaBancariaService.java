package ec.edu.ec.api.application.service;

import java.math.BigDecimal;

import ec.edu.ec.api.application.interceptors.MedirTiempo;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class CuentaBancariaService {

     @MedirTiempo
    public BigDecimal agregaMonto(String numeroCuenta, BigDecimal monto) {
        System.out.println("Hilo:"+ Thread.currentThread().threadId());

        try {
            Thread.sleep(1000); // Simula un retraso de 1 segundo
        }
        catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Lógica para agregar el monto a la cuenta bancaria
        BigDecimal saldoActual = BigDecimal.valueOf(99.00);
        saldoActual = saldoActual.add(monto);
        return saldoActual; 
    }
 @MedirTiempo
    public BigDecimal restaMonto(String numeroCuenta, BigDecimal monto) {
        
        System.out.println("Hilo:"+ Thread.currentThread().threadId());
     
        try {
            Thread.sleep(1000); // Simula un retraso de 1 segundo
        }
        catch (InterruptedException e) {
            e.printStackTrace();
        }        
        // Lógica para restar el monto de la cuenta bancaria
        BigDecimal saldoActual = BigDecimal.valueOf(99.00);
        saldoActual = saldoActual.subtract(monto);
        return saldoActual; 
    }


   
    public Uni<BigDecimal> agregaMontoPromesa(String numeroCuenta, BigDecimal monto) {
        return Uni.createFrom().item(this.agregaMonto(numeroCuenta, monto));    
    }
 
    public Uni<BigDecimal> restaMontoPromesa(String numeroCuenta, BigDecimal monto) {
        return Uni.createFrom().item(this.restaMonto(numeroCuenta, monto));
    }

    
}
