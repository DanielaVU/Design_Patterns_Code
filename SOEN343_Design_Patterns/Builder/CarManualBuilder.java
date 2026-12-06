package builder;

import java.util.ArrayList;
import java.util.List;

public class CarManualBuilder implements Builder {
    private Manual manual = new Manual();
    public void reset() { manual = new Manual(); }
    public void setSeats(int number) { manual.instructions.add("Seat capacity: " + number); }
    public void setEngine(Engine engine) { manual.instructions.add("Engine: " + engine.getName()); }
    public void setTripComputer() { manual.instructions.add("Use the trip computer to track distance"); }
    public void setGPS() { manual.instructions.add("Use GPS for navigation"); }
    public Manual getResult() { Manual result = manual; reset(); return result; }
}
