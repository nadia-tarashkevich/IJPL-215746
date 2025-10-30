package com.example.altenter;

/**
 * Represents a field discovered by {@link ModelInjectableUtil#findFields(Class, AnnotationProcessorService)}.
 */
public class ModelClassField {
    private final String name;

    public ModelClassField(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
