package sn.coumba.l2gl.app.repo;

import sn.coumba.l2gl.app.model.Identifiable;
import java.util.List;
import java.util.Optional;

public interface Crud<T extends Identifiable> {
    void create(T entity);
    T read(Long id);
    Optional<T> readOpt(Long id);
    void update(T entity);
    void delete(Long id);
    List<T> findAll();
}