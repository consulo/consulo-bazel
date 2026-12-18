package org.jetbrains.bazel.languages.starlark.references;

import org.jetbrains.bazel.languages.starlark.psi.StarlarkElement;

import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;

public class StarlarkResolveNameProcessor implements Predicate<StarlarkElement> {
    private final List<StarlarkElement> myResult;
    private final String myName;

    public StarlarkResolveNameProcessor(List<StarlarkElement> result, String name) {
        myResult = result;
        myName = name;
    }

    public List<StarlarkElement> getResult() {
        return myResult;
    }

    @Override
    public boolean test(StarlarkElement currentElement) {
        return !Objects.equals(currentElement.getName(), myName) || !myResult.add(currentElement);
    }
}
