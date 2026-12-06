package command;

import java.util.ArrayDeque;
import java.util.Deque;

public class Main {
    public static void main(String[] args) {
        Light light = new Light(); GarageDoor garage = new GarageDoor();
        SimpleRemoteControl remote = new SimpleRemoteControl();
        remote.setCommand(new LightOnCommand(light));
        remote.buttonWasPressed(); remote.buttonWasPressed();
        remote.setCommand(new GarageDoorOpenCommand(garage)); remote.buttonWasPressed();
        remote.undoButtonWasPressed(); remote.undoButtonWasPressed(); remote.undoButtonWasPressed();
        if (light.isOn() || garage.isOpen()) { throw new AssertionError("Undo failed"); }
    }
}
