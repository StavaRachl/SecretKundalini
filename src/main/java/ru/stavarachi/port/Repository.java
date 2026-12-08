package ru.stavarachi.port;

import java.util.List;
import java.util.Optional;

public interface Repository<T, ID> {
    List<T> findAll();

    void save(T entity);

    Optional<T> findById(ID id);

    void update(T entity);
}
