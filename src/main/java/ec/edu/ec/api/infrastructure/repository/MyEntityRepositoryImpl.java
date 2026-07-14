package ec.edu.ec.api.infrastructure.repository;

import ec.edu.ec.api.domain.model.MyEntity;
import ec.edu.ec.api.domain.repository.MyEntityRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class MyEntityRepositoryImpl implements MyEntityRepository {

    @PersistenceContext
    EntityManager entityManager;

    @Override
    public List<MyEntity> findAll() {
        return entityManager.createQuery("SELECT e FROM MyEntity e", MyEntity.class).getResultList();
    }

    @Override
    public Optional<MyEntity> findById(Long id) {
        return Optional.ofNullable(entityManager.find(MyEntity.class, id));
    }

    @Override
    public MyEntity save(MyEntity entity) {
        if (entity.id == null) {
            entityManager.persist(entity);
            return entity;
        }
        return entityManager.merge(entity);
    }

    @Override
    public void delete(Long id) {
        findById(id).ifPresent(entityManager::remove);
    }
}
