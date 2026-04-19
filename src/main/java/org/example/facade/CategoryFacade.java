package org.example.facade;

import org.example.domain.Category;
import org.example.domain.OperationType;
import org.example.service.FinanceService;

import com.google.inject.Inject;
import java.util.List;
import java.util.UUID;

public class CategoryFacade {
    private final FinanceService financeService;

    @Inject
    public CategoryFacade(FinanceService financeService) {
        this.financeService = financeService;
    }

    public Category create(String name, OperationType type) {
        return financeService.createCategory(name, type);
    }

    public void rename(UUID categoryId, String newName) {
        financeService.updateCategoryName(categoryId, newName);
    }

    public void delete(UUID categoryId) {
        financeService.deleteCategory(categoryId);
    }

    public List<Category> findAll() {
        return financeService.getAllCategories();
    }
}
