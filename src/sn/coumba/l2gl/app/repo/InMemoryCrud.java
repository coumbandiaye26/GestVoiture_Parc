package sn.coumba.l2gl.app.repo;

import sn.coumba.l2gl.app.model.Identifiable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class InMemoryCrud<T extends Identifiable> implements Crud<T> {

    protected Map<Long, T> storage = new HashMap<>();

    @Override
    public void create(T entity) {
        if (entity == null) {
            throw new IllegalArgumentException("Erreur : l'entité à créer ne peut pas être nulle.");
        }

        if (storage.containsKey(entity.getId())) {
            throw new IllegalArgumentException("Erreur : une entité avec l'id " + entity.getId() + " existe déjà.");
        }

        storage.put(entity.getId(), entity);
    }

    @Override
    public T read(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("Erreur : l'id recherché ne peut pas être nul.");
        }

        T entity = storage.get(id);

        if (entity == null) {
            throw new IllegalArgumentException("Erreur : aucune entité trouvée avec l'id " + id + ".");
        }

        return entity;
    }

    @Override
    public Optional<T> readOpt(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("Erreur : l'id recherché ne peut pas être nul.");
        }

        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public void update(T entity) {
        if (entity == null) {
            throw new IllegalArgumentException("Erreur : l'entité à mettre à jour ne peut pas être nulle.");
        }

        if (!storage.containsKey(entity.getId())) {
            throw new IllegalArgumentException("Erreur : impossible de mettre à jour, l'entité avec l'id " + entity.getId() + " n'existe pas.");
        }

        storage.put(entity.getId(), entity);
    }

    @Override
    public void delete(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("Erreur : l'id à supprimer ne peut pas être nul.");
        }

        if (!storage.containsKey(id)) {
            throw new IllegalArgumentException("Erreur : impossible de supprimer, aucune entité avec l'id " + id + ".");
        }

        storage.remove(id);
    }
    @Override
    public List<T> findAll() {
        return new ArrayList<>(storage.values());
    }
}