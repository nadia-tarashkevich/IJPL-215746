package com.example.altenter;

import org.jetbrains.annotations.Nullable;

import java.util.List;

/**
 * Class containing the method shown in the screenshot region.
 */
public class ModelClassConstructor {

    @Nullable
    private Object bestConstructor;

    @Nullable
    private ModelClassConstructor getBestConstructorFor(Object adaptable) {
        // Place your caret after this comment and start typing to trigger the UI:
        // Type here: ModelInjectableUtil.findF
        ModelInjectableUtil.findFi
        if (bestConstructor != null) {
            return (ModelClassConstructor) bestConstructor; // dummy cast to use the field
        }
        return null;
    }

    // A helper method showing a plausible usage of the utility to ensure imports, etc.
    public List<ModelClassField> discover(Class<?> type, AnnotationProcessorService service) {
        return ModelInjectableUtil.findFields(type, service);
    }
}
