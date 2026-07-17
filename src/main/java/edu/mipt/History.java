package edu.mipt;

import java.util.ArrayDeque;
import java.util.Deque;

public class History {
    private final Deque<Command> history = new ArrayDeque<>();

    public void add(Command command) {
        history.push(command);
    }

    public void undo() {
        if (history.isEmpty()) {
            return;
        }

        Command command = history.pop();
        command.undo();
    }
}
