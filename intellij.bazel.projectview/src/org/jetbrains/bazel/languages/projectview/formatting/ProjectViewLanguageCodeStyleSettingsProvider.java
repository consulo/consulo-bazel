package org.jetbrains.bazel.languages.projectview.formatting;

import consulo.annotation.component.ExtensionImpl;
import consulo.bazel.projectview.localize.BazelProjectViewLocalize;
import consulo.language.Language;
import consulo.language.codeStyle.property.CodeStyleDescription;
import consulo.language.codeStyle.property.LanguageCodeStyleProvider;
import consulo.language.codeStyle.property.StandardCodeStyle;
import consulo.language.codeStyle.property.StandardCodeStylePages;
import org.jetbrains.bazel.languages.projectview.base.ProjectViewFileType;
import org.jetbrains.bazel.languages.projectview.base.ProjectViewLanguage;

import java.util.List;

// consulo: the code style is described by typed properties, the page is built from them
@ExtensionImpl
public class ProjectViewLanguageCodeStyleSettingsProvider implements LanguageCodeStyleProvider {
    @Override
    public Language getLanguage() {
        return ProjectViewLanguage.INSTANCE;
    }

    @Override
    public void describe(CodeStyleDescription description) {
        description.defaults()
            .set(StandardCodeStyle.LINE_COMMENT_AT_FIRST_COLUMN, false)
            .set(StandardCodeStyle.LINE_COMMENT_ADD_SPACE, true)
            .set(StandardCodeStyle.TAB_SIZE, 2)
            .set(StandardCodeStyle.INDENT_SIZE, 2)
            .set(StandardCodeStyle.CONTINUATION_INDENT_SIZE, 2);

        // consulo: there is no formatter which reads the continuation indent
        description.indents(List.of(
            StandardCodeStyle.USE_TAB_CHARACTER,
            StandardCodeStyle.SMART_TABS,
            StandardCodeStyle.TAB_SIZE,
            StandardCodeStyle.INDENT_SIZE,
            StandardCodeStyle.KEEP_INDENTS_ON_EMPTY_LINES
        ));
        description.page(StandardCodeStylePages.INDENTS)
            .sample(BazelProjectViewLocalize.codestyleSample(), ProjectViewFileType.INSTANCE);
    }
}
