package ec.edu.ec.api.infrastructure.repository;

import ec.edu.ec.api.domain.model.Auditoria;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class AuditoriaRepositoryImpl implements PanacheRepository<Auditoria> {
}
