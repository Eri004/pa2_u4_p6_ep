package ec.edu.ec.api.application.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class MailService {

    public void enviarMail(String destinatario, String asunto, String cuerpo) {
       
        System.out.println("Hilo:"+ Thread.currentThread().threadId());
        
         try {
            Thread.sleep(1000); // Simula un retraso de 1 segundo
        }
        catch (InterruptedException e) {
            e.printStackTrace();
        }
       
        // Lógica para enviar el correo electrónico
        System.out.println("Enviando correo a: " + destinatario);
        System.out.println("Asunto: " + asunto);
        System.out.println("Cuerpo: " + cuerpo);

    }
}
