package org.example.factory;

import org.example.domain.Category;
import org.example.domain.OperationType;

public interface CategoryFactory {
    Category create(String name, OperationType type);
}
