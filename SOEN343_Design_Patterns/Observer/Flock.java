package observer;

import java.util.*;

public class Flock implements Quackable {
    private final List<Quackable> quackers = new ArrayList<>();
    private final List<Observer> observers = new ArrayList<>();
    public void add(Quackable quacker) {
        quackers.add(quacker);
        for (Observer observer : observers) { quacker.registerObserver(observer); }
    }
    public void quack() {
        Iterator<Quackable> iterator = quackers.iterator();
        while (iterator.hasNext()) { iterator.next().quack(); }
    }
    public void registerObserver(Observer observer) {
        observers.add(observer);
        for (Quackable quacker : quackers) { quacker.registerObserver(observer); }
    }
    public void notifyObservers() {
        for (Quackable quacker : quackers) { quacker.notifyObservers(); }
    }
}
