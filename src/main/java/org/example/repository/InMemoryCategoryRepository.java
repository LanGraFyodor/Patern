package org.example.repository;

import org.example.domain.Category;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryCategoryRepository implements Repository<Category, UUID> {
    private final Map<UUID, Category> storage = new ConcurrentHashMap<>();

    @Override
    public Category save(Category entity) {
        storage.put(entity.getId(), entity);
        return entity;
    }

    @Override
    public Optional<Category> findById(UUID id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<Category> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public void deleteById(UUID id) {
        storage.remove(id);
    }

    @Override
    public void deleteAll() {
        storage.clear();
    }
}
