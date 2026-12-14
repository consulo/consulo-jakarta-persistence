package com.intellij.persistence.run;

import consulo.codeEditor.Editor;
import consulo.execution.configuration.RunProfile;
import consulo.execution.configuration.RunProfileState;
import consulo.execution.executor.Executor;
import consulo.execution.runner.ExecutionEnvironment;
import consulo.project.Project;
import consulo.ui.ex.action.AnActionEvent;
import consulo.ui.image.Image;

import java.util.function.Consumer;

/**
 * Stub for ConsoleRunConfiguration - run configuration for persistence query consoles.
 * Implements RunProfile so it can be used with ExecutionEnvironment.
 */
public class ConsoleRunConfiguration implements RunProfile {
    public String USER_CFG_CLASS;

    private ConsoleContextProvider.ConsoleContext myConsoleContext;
    private String myName;
    private Project myProject;

    public ConsoleRunConfiguration() {
    }

    public ConsoleContextProvider.ConsoleContext getConsoleContext() {
        return myConsoleContext;
    }

    public void setConsoleContext(ConsoleContextProvider.ConsoleContext context) {
        myConsoleContext = context;
    }

    @Override
    public String getName() {
        return myName;
    }

    public void setName(String name) {
        myName = name;
    }

    public Project getProject() {
        return myProject;
    }

    public void setProject(Project project) {
        myProject = project;
    }

    @Override
    public ConsoleRunConfiguration clone() {
        ConsoleRunConfiguration copy = new ConsoleRunConfiguration();
        copy.myConsoleContext = myConsoleContext;
        copy.myName = myName;
        copy.myProject = myProject;
        copy.USER_CFG_CLASS = USER_CFG_CLASS;
        return copy;
    }

    public static void chooseConfigurationType(
        Project project,
        Editor editor,
        AnActionEvent event,
        Consumer<ConsoleRunConfiguration> consumer
    ) {
        // TODO: implement configuration type chooser
        ConsoleRunConfiguration config = new ConsoleRunConfiguration();
        config.myProject = project;
        consumer.accept(config);
    }

    @Override
    public RunProfileState getState(Executor executor, ExecutionEnvironment env) {
        return null;
    }

    @Override
    public Image getIcon() {
        return null;
    }
}
