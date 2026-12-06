package observer;

import java.util.*;

public class GooseAdapter implements Quackable {
    private final Goose goose;
    private final Observable observable = new Observable(this);
    public GooseAdapter(Goose goose) { this.goose = goose; }
    public void quack() { goose.honk(); notifyObservers(); }
    public void registerObserver(Observer observer) { observable.registerObserver(observer); }
    public void notifyObservers() { observable.notifyObservers(); }
    public String toString() { return "Goose"; }
}
