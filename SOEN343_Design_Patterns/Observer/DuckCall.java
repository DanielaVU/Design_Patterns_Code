package observer;

import java.util.*;

public class DuckCall implements Quackable {
    private final Observable observable = new Observable(this);
    public void quack() { System.out.println("Kwak"); notifyObservers(); }
    public void registerObserver(Observer observer) { observable.registerObserver(observer); }
    public void notifyObservers() { observable.notifyObservers(); }
    public String toString() { return "DuckCall"; }
}
