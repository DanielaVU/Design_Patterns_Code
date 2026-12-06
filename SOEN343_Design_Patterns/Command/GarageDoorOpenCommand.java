package command;

import java.util.ArrayDeque;
import java.util.Deque;

public class GarageDoorOpenCommand implements Command {
    private final GarageDoor door;
    private final Deque<Boolean> history = new ArrayDeque<>();
    public GarageDoorOpenCommand(GarageDoor door) { this.door = door; }
    public void execute() { history.push(door.isOpen()); door.up(); }
    public void undo() { if (!history.isEmpty()) { if (history.pop()) { door.up(); } else { door.down(); } } }
}
