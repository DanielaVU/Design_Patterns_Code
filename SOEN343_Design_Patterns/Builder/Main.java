package builder;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        VacationPlan plan = new VacationPlan.Builder().hotel("Park hotel").admissionTickets(2)
                .addEvent("Evening show").reserveRestaurant("Park restaurant").build();
        System.out.println(plan);
        Director director = new Director();
        CarBuilder carBuilder = new CarBuilder();
        director.makeSportsCar(carBuilder);
        System.out.println(carBuilder.getResult());
        CarManualBuilder manualBuilder = new CarManualBuilder();
        director.makeSportsCar(manualBuilder);
        System.out.println(manualBuilder.getResult());
        director.makeSUV(carBuilder);
        System.out.println(carBuilder.getResult());
        HouseBuilder houseBuilder = new HouseBuilder();
        houseBuilder.buildWalls(); houseBuilder.buildDoors(); houseBuilder.buildWindows(); houseBuilder.buildRoof();
        houseBuilder.buildGarage(); System.out.println(houseBuilder.getResult());
    }
}
