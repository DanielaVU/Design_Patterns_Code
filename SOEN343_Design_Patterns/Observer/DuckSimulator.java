package observer;

import java.util.*;

public class DuckSimulator {
    public void simulate(AbstractDuckFactory factory) {
        Flock flockOfDucks = new Flock();
        flockOfDucks.add(factory.createRedheadDuck());
        flockOfDucks.add(factory.createDuckCall());
        flockOfDucks.add(factory.createRubberDuck());
        flockOfDucks.add(new GooseAdapter(new Goose()));
        Flock flockOfMallards = new Flock();
        for (int i = 0; i < 4; i++) { flockOfMallards.add(factory.createMallardDuck()); }
        flockOfDucks.add(flockOfMallards);
        Quackologist observer = new Quackologist();
        flockOfDucks.registerObserver(observer);
        flockOfDucks.quack();
        System.out.println("Counted quacks: " + QuackCounter.getQuacks());
        System.out.println("Notifications: " + observer.getNotifications());
        if (observer.getNotifications() != 8) { throw new AssertionError("Missing notification"); }
    }
}
