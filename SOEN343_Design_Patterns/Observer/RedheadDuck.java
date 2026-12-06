package observer;

import java.util.*;

public class RedheadDuck implements Quackable {
    private final Observable observable = new Observable(this);
    public void quack() { System.out.println("Quack"); notifyObservers(); }
    public void registerObserver(Observer observer) { observable.registerObserver(observer); }
    public void notifyObservers() { observable.notifyObservers(); }
    public String toString() { return "RedheadDuck"; }
}
