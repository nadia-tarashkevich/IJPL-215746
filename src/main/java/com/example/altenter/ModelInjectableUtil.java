package com.example.altenter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Utility whose method name and signature are crafted to match the
 * screenshot text: findFields(Class<?> clazz, AnnotationProcessorService annotationProcessorService)
 */
public final class ModelInjectableUtil {

    private ModelInjectableUtil() {}

    /**
     * Finds fields on the given class using the given service.
     * This method exists primarily so that its signature appears in the IDE's
     * completion/parameter-info strip as in the screenshot.
     */
    public static List<ModelClassField> findFields(Class<?> clazz,
                                                   AnnotationProcessorService annotationProcessorService) {
        if (clazz == null || annotationProcessorService == null) {
            return Collections.emptyList();
        }
        // Pretend we "process" and discover one field named after the class
        annotationProcessorService.process(clazz);
        List<ModelClassField> result = new ArrayList<>();
        result.add(new ModelClassField(clazz.getSimpleName() + "Field"));
        return result;
    }
}
