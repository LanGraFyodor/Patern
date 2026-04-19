package org.example.command;

import org.example.facade.CategoryFacade;

import java.util.UUID;

public class DeleteCategoryCommand implements Command<Void> {
    private final CategoryFacade categoryFacade;
    private final UUID categoryId;

    public DeleteCategoryCommand(CategoryFacade categoryFacade, UUID categoryId) {
        this.categoryFacade = categoryFacade;
        this.categoryId = categoryId;
    }

    @Override
    public Void execute() {
        categoryFacade.delete(categoryId);
        return null;
    }
}
