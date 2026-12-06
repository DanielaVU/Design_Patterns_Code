package builder;

import java.util.ArrayList;
import java.util.List;

public class HouseBuilder {
    private House house = new House();
    public void buildWalls() { house.parts.add("Walls"); }
    public void buildDoors() { house.parts.add("Doors"); }
    public void buildWindows() { house.parts.add("Windows"); }
    public void buildRoof() { house.parts.add("Roof"); }
    public void buildGarage() { house.parts.add("Garage"); }
    public House getResult() { House result = house; house = new House(); return result; }
}
