package command;

import java.util.ArrayDeque;
import java.util.Deque;

public class Light {
    private boolean on;
    public void on() { on = true; System.out.println("Light on"); }
    public void off() { on = false; System.out.println("Light off"); }
    public boolean isOn() { return on; }
}
