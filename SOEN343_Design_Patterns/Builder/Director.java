package builder;

import java.util.ArrayList;
import java.util.List;

public class Director {
    public void makeSportsCar(Builder builder) {
        builder.reset(); builder.setSeats(2); builder.setEngine(new SportEngine());
        builder.setTripComputer(); builder.setGPS();
    }
    public void makeSUV(Builder builder) {
        builder.reset(); builder.setSeats(5); builder.setEngine(new SUVEngine()); builder.setGPS();
    }
}
