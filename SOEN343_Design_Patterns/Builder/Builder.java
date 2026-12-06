package builder;

import java.util.ArrayList;
import java.util.List;

public interface Builder {
    void reset();
    void setSeats(int number);
    void setEngine(Engine engine);
    void setTripComputer();
    void setGPS();
}
