package command;

import java.util.ArrayDeque;
import java.util.Deque;

public class LightOffCommand implements Command {
    private final Light light;
    private final Deque<Boolean> history = new ArrayDeque<>();
    public LightOffCommand(Light light) { this.light = light; }
    public void execute() { history.push(light.isOn()); light.off(); }
    public void undo() { if (!history.isEmpty()) { if (history.pop()) { light.on(); } else { light.off(); } } }
}
