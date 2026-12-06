package command;

import java.util.ArrayDeque;
import java.util.Deque;

public class SimpleRemoteControl {
    private Command slot;
    private final Deque<Command> history = new ArrayDeque<>();
    public void setCommand(Command command) { slot = command; }
    public void buttonWasPressed() {
        if (slot != null) { slot.execute(); history.push(slot); }
    }
    public void undoButtonWasPressed() { if (!history.isEmpty()) { history.pop().undo(); } }
}
