package observer;

import java.util.*;

public class QuackCounter implements Quackable {
    private final Quackable duck;
    private static int numberOfQuacks;
    public QuackCounter(Quackable duck) { this.duck = duck; }
    public void quack() { duck.quack(); numberOfQuacks++; }
    public void registerObserver(Observer observer) { duck.registerObserver(observer); }
    public void notifyObservers() { duck.notifyObservers(); }
    public static int getQuacks() { return numberOfQuacks; }
}
