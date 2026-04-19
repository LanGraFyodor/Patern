package org.example.factory;

import org.example.domain.Category;
import org.example.domain.OperationType;

public class DefaultCategoryFactory implements CategoryFactory {
    @Override
    public Category create(String name, OperationType type) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Название категории не может быть пустым");
        }
        if (type == null) {
            throw new IllegalArgumentException("Тип категории обязателен");
        }
        return new Category(type, name.trim());
    }
}
