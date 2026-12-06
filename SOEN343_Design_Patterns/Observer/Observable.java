package observer;

import java.util.*;

public class Observable implements QuackObservable {
    private final List<Observer> observers = new ArrayList<>();
    private final QuackObservable duck;
    public Observable(QuackObservable duck) { this.duck = duck; }
    public void registerObserver(Observer observer) { observers.add(observer); }
    public void notifyObservers() {
        for (Observer observer : new ArrayList<>(observers)) { observer.update(duck); }
    }
}
