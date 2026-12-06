package builder;

import java.util.ArrayList;
import java.util.List;

public class Car {
    int seats;
    Engine engine;
    boolean tripComputer;
    boolean gps;
    public String toString() {
        return "Car: " + seats + " seats, " + engine.getName() + ", trip computer=" + tripComputer + ", GPS=" + gps;
    }
}
