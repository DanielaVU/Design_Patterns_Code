package command;

import java.util.ArrayDeque;
import java.util.Deque;

public class GarageDoor {
    private boolean open;
    public void up() { open = true; System.out.println("Garage door open"); }
    public void down() { open = false; System.out.println("Garage door closed"); }
    public void stop() { System.out.println("Garage door stopped"); }
    public void lightOn() { System.out.println("Garage light on"); }
    public void lightOff() { System.out.println("Garage light off"); }
    public boolean isOpen() { return open; }
}
