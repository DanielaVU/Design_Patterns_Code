package observer;

import java.util.*;

public interface QuackObservable {
    void registerObserver(Observer observer);
    void notifyObservers();
}
