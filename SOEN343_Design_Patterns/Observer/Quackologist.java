package observer;

import java.util.*;

public class Quackologist implements Observer {
    private int notifications;
    public void update(QuackObservable duck) {
        notifications++;
        System.out.println("Quackologist: " + duck + " just quacked.");
    }
    public int getNotifications() { return notifications; }
}
