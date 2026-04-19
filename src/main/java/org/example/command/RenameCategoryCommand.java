package org.example.command;

import org.example.facade.CategoryFacade;

import java.util.UUID;

public class RenameCategoryCommand implements Command<Void> {
    private final CategoryFacade categoryFacade;
    private final UUID categoryId;
    private final String newName;

    public RenameCategoryCommand(CategoryFacade categoryFacade, UUID categoryId, String newName) {
        this.categoryFacade = categoryFacade;
        this.categoryId = categoryId;
        this.newName = newName;
    }

    @Override
    public Void execute() {
        categoryFacade.rename(categoryId, newName);
        return null;
    }
}
