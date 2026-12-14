package com.intellij.persistence.run;

import consulo.ui.annotation.RequiredUIAccess;
import consulo.ui.ex.action.AnAction;
import consulo.ui.ex.action.AnActionEvent;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;

/**
 * Stub for ConsoleHistoryModel - manages command history for query consoles.
 */
public class ConsoleHistoryModel {
    private final List<String> myHistory = new ArrayList<>();
    private int myCurrentIndex = -1;

    public ConsoleHistoryModel() {
    }

    public void addToHistory(String command) {
        if (command != null && !command.trim().isEmpty()) {
            myHistory.add(command);
            myCurrentIndex = myHistory.size();
        }
    }

    public boolean hasHistory(boolean forward) {
        if (forward) {
            return myCurrentIndex < myHistory.size() - 1;
        } else {
            return myCurrentIndex > 0;
        }
    }

    public String getHistoryNext() {
        if (myCurrentIndex < myHistory.size() - 1) {
            myCurrentIndex++;
            return myHistory.get(myCurrentIndex);
        }
        return null;
    }

    public String getHistoryPrev() {
        if (myCurrentIndex > 0) {
            myCurrentIndex--;
            return myHistory.get(myCurrentIndex);
        }
        return null;
    }

    public static AnAction createHistoryAction(
        ConsoleHistoryModel model,
        boolean next,
        BiConsumer<AnActionEvent, String> historyTextConsumer
    ) {
        return new AnAction(next ? "Next History" : "Previous History") {
            @Override
            @RequiredUIAccess
            public void actionPerformed(AnActionEvent e) {
                String text = next ? model.getHistoryNext() : model.getHistoryPrev();
                historyTextConsumer.accept(e, text);
            }
        };
    }
}
