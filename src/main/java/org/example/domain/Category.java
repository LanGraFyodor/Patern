package org.example.domain;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;
import java.util.UUID;

public class Category {
    private final UUID id;
    private final OperationType type;
    private String name;

    @JsonCreator
    public Category(
            @JsonProperty("id") UUID id,
            @JsonProperty("type") OperationType type,
            @JsonProperty("name") String name) {
        this.id = id;
        this.type = type;
        this.name = name;
    }

    public Category(OperationType type, String name) {
        this(UUID.randomUUID(), type, name);
    }

    public UUID getId() {
        return id;
    }

    public OperationType getType() {
        return type;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Category category = (Category) o;
        return Objects.equals(id, category.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return String.format("Категория [ID: %s, Тип: %s, Название: '%s']", id.toString().substring(0, 8), type, name);
    }
}
