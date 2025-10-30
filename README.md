# Broken Alt+Enter — Repro Project

This tiny Gradle Java project is designed to reproduce the IDE UI seen in `broken-alt-enter.png` — the gray parameter-info/completion strip at the top that shows a method signature, along with the yellow light bulb intentions icon.

## How to reproduce the screenshot in IntelliJ IDEA

1. Open this folder as a project in IntelliJ IDEA (the Community edition is fine).
2. Wait for Gradle sync to finish.
3. In the Project tool window, open:
   `src/main/java/com/example/altenter/ModelClassConstructor.java`.
4. Put the caret inside the method body of `getBestConstructorFor(Object adaptable)` after the comment `// Type here`.
5. Start typing: `ModelInjectableUtil.findF`
   - You should see the completion/parameter info strip like in the screenshot, showing a candidate:
     `ModelInjectableUtil.findFields(Class<?> clazz, AnnotationProcessorService annotationProcessorService) : List<ModelClassField>`
6. Press `Alt+Enter` on the highlighted symbol or on the yellow light bulb in the gutter to see intentions. You should now have the same UI elements as in `broken-alt-enter.png`.

If you do not see the strip:
- Press `Ctrl+P` (Parameter Info) after `findF` to force it.
- Or press `Ctrl+Shift+Space` (Smart Completion) while the caret is inside the call parentheses.

## Project structure
```
src/
 └─ main/
    └─ java/
       └─ com/example/altenter/
          ├─ AnnotationProcessorService.java
          ├─ ModelClassConstructor.java
          ├─ ModelClassField.java
          └─ ModelInjectableUtil.java
```

The code is intentionally minimal; names and signatures match the text visible in the screenshot so the IDE displays the same hints.
