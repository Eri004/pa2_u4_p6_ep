package ec.edu.ec.api.domain.repository;

import ec.edu.ec.api.domain.model.MyEntity;

import java.util.List;
import java.util.Optional;

public interface MyEntityRepository {

    List<MyEntity> findAll();

    Optional<MyEntity> findById(Long id);

    MyEntity save(MyEntity entity);

    void delete(Long id);
}
