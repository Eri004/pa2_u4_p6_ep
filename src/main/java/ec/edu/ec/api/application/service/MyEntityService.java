package ec.edu.ec.api.application.service;

import ec.edu.ec.api.domain.model.MyEntity;
import ec.edu.ec.api.domain.repository.MyEntityRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class MyEntityService {

    private final MyEntityRepository repository;

    @Inject
    public MyEntityService(MyEntityRepository repository) {
        this.repository = repository;
    }

    public List<MyEntity> findAll() {
        return repository.findAll();
    }

    public Optional<MyEntity> findById(Long id) {
        return repository.findById(id);
    }

    @Transactional
    public MyEntity save(MyEntity entity) {
        return repository.save(entity);
    }

    @Transactional
    public void delete(Long id) {
        repository.delete(id);
    }
}
