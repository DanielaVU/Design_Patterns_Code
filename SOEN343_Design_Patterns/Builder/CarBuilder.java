package builder;

import java.util.ArrayList;
import java.util.List;

public class CarBuilder implements Builder {
    private Car car = new Car();
    public void reset() { car = new Car(); }
    public void setSeats(int number) { car.seats = number; }
    public void setEngine(Engine engine) { car.engine = engine; }
    public void setTripComputer() { car.tripComputer = true; }
    public void setGPS() { car.gps = true; }
    public Car getResult() { Car result = car; reset(); return result; }
}
