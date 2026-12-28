package org.jetbrains.bazel.languages.projectview.base;

import consulo.bazel.projectview.localize.BazelProjectViewLocalize;
import consulo.language.Language;
import consulo.localize.LocalizeValue;

public class ProjectViewLanguage extends Language {
    public static final ProjectViewLanguage INSTANCE = new ProjectViewLanguage();

    private ProjectViewLanguage() {
        super("ProjectView");
    }

    // consulo: the page of the code style has the name of the language
    @Override
    public LocalizeValue getDisplayName() {
        return BazelProjectViewLocalize.bazelLanguageCodestyleDisplayName();
    }
}
