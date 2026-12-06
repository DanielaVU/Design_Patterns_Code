package command;

import java.util.ArrayDeque;
import java.util.Deque;

public interface Command {
    void execute();
    void undo();
}
