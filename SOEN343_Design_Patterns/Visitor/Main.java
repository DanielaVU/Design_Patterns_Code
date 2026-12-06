package visitor;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Menu diner = new Menu("DINER MENU"); Menu dessert = new Menu("DESSERT MENU");
        diner.add(new MenuItem("Pasta", 3.89, true)); diner.add(new MenuItem("BLT", 2.99, false));
        dessert.add(new MenuItem("Apple Pie", 1.59, true)); diner.add(dessert);
        PriceVisitor price = new PriceVisitor(); diner.accept(price);
        System.out.printf("Total: %.2f%n", price.getTotal());
        diner.accept(new VegetarianVisitor());
    }
}
