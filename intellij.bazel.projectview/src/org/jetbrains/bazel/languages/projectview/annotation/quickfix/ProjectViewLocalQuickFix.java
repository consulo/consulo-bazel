package org.jetbrains.bazel.languages.projectview.annotation.quickfix;

import consulo.application.dumb.DumbAware;
import consulo.language.editor.inspection.FileModifier;
import consulo.language.editor.inspection.LocalQuickFix;
import consulo.language.editor.inspection.ProblemDescriptor;
import consulo.language.psi.PsiElement;
import consulo.language.psi.PsiFile;
import consulo.localize.LocalizeValue;
import consulo.project.Project;
import org.jetbrains.bazel.languages.projectview.annotation.suppress.ProjectViewSuppressActions.ProjectViewActionWithSuppressOptions;
import org.jspecify.annotations.Nullable;

import java.util.List;

/**
 * A quick fix of a project view problem, with the suppress actions of the problem in its submenu. It delegates to the given fix.
 */
// consulo: the ModCommand API does not exist in Consulo; the action is a classic LocalQuickFix and has no
// asIntention()/asModCommandAction(); the wrapped fixes are DumbAware (upstream isDumbAware delegates)
public class ProjectViewLocalQuickFix implements ProjectViewActionWithSuppressOptions, LocalQuickFix, DumbAware {

    private final List<? extends LocalQuickFix> mySuppressActions;

    private final LocalQuickFix myFix;

    public ProjectViewLocalQuickFix(
        LocalQuickFix action,
        List<? extends LocalQuickFix> suppressActions
    ) {
        mySuppressActions = suppressActions;
        myFix = action;
    }

    // consulo: overload for the upstream default argument (suppressActions = emptyList())
    public ProjectViewLocalQuickFix(LocalQuickFix action) {
        this(action, List.of());
    }

    @Override
    public List<? extends LocalQuickFix> getSuppressActions() {
        return mySuppressActions;
    }

    @Override
    public LocalizeValue getName() {
        return myFix.getName();
    }

    @Override
    public boolean isAvailable(ProblemDescriptor descriptor) {
        return myFix.isAvailable(descriptor);
    }

    @Override
    public void applyFix(Project project, ProblemDescriptor descriptor) {
        myFix.applyFix(project, descriptor);
    }

    @Override
    public boolean startInWriteAction() {
        return myFix.startInWriteAction();
    }

    @Override
    public @Nullable PsiElement getElementToMakeWritable(PsiFile currentFile) {
        return myFix.getElementToMakeWritable(currentFile);
    }

    @Override
    public @Nullable FileModifier getFileModifierForPreview(PsiFile target) {
        return myFix.getFileModifierForPreview(target);
    }
}
