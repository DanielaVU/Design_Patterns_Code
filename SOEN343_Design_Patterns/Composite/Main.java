package composite;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        MenuComponent pancake = new Menu("PANCAKE HOUSE MENU", "Breakfast");
        MenuComponent diner = new Menu("DINER MENU", "Lunch");
        MenuComponent cafe = new Menu("CAFE MENU", "Dinner");
        MenuComponent dessert = new Menu("DESSERT MENU", "Dessert of course!");
        MenuComponent allMenus = new Menu("ALL MENUS", "All menus combined");
        allMenus.add(pancake); allMenus.add(diner); allMenus.add(cafe);
        pancake.add(new MenuItem("Blueberry Pancakes", "Pancakes with blueberries", true, 3.49));
        diner.add(new MenuItem("Pasta", "Spaghetti with Marinara Sauce, and a slice of sourdough bread", true, 3.89));
        diner.add(new MenuItem("BLT", "Bacon, lettuce and tomato", false, 2.99));
        diner.add(dessert);
        dessert.add(new MenuItem("Apple Pie", "Apple pie with a flaky crust", true, 1.59));
        cafe.add(new MenuItem("Veggie Burger", "Veggie burger on a bun", true, 3.99));
        new Waitress(allMenus).printMenu();
        if (diner.getChild(2) != dessert) { throw new AssertionError("Dessert not nested"); }
    }
}
