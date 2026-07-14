package ec.edu.ec.api.application.interceptors;

import java.time.LocalDateTime;

import ec.edu.ec.api.domain.model.Auditoria;
import jakarta.annotation.Priority;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Auditar
@Interceptor
@Priority(Interceptor.Priority.APPLICATION)
public class AuditarInterceptor {

    @AroundInvoke
    public Object medir(InvocationContext context) throws Exception {
        long inicio = System.currentTimeMillis();
        try {
            return context.proceed();
        } finally {
            long fin = System.currentTimeMillis();
            long tiempoEjecucion = fin - inicio;

            String nombreMetodo = context.getMethod().getName();
            System.out.println("[Auditar] Metodo: " + nombreMetodo
                    + " | Tiempo de ejecucion: " + tiempoEjecucion + " ms");

            Auditoria auditoria = new Auditoria();
            auditoria.setNombreMetodo(nombreMetodo);
            auditoria.setFechaHoraEjecucion(LocalDateTime.now());
            auditoria.setTiempoEjecucionMs(tiempoEjecucion);
            auditoria.persist();
        }
    }
}
