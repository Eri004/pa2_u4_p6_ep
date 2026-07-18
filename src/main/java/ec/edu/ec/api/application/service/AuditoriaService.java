package ec.edu.ec.api.application.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class AuditoriaService {

    public void auditar (String txt){

        System.out.println("Hilo:"+ Thread.currentThread().threadId());
        
         try {
            Thread.sleep(1000); // Simula un retraso de 1 segundo
        }
        catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println(txt);
    }    
}
