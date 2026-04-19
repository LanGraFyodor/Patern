package org.example.command;

import org.example.domain.Category;
import org.example.domain.OperationType;
import org.example.facade.CategoryFacade;

public class CreateCategoryCommand implements Command<Category> {
    private final CategoryFacade categoryFacade;
    private final String name;
    private final OperationType type;

    public CreateCategoryCommand(CategoryFacade categoryFacade, String name, OperationType type) {
        this.categoryFacade = categoryFacade;
        this.name = name;
        this.type = type;
    }

    @Override
    public Category execute() {
        return categoryFacade.create(name, type);
    }
}
