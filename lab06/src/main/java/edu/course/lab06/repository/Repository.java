package edu.course.lab06.repository;

import java.util.List;
import java.util.Optional;

public interface Repository<ID, T> {
    void save(ID id, T entity);
    Optional<T> findById(ID id);
    boolean deleteById(ID id);
    List<T> findAll();
    int size();
    boolean isEmpty();
}