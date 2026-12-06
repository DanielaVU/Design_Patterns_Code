package iterator;

import java.util.*;

public class PancakeHouseMenu implements Menu {
    private final List<MenuItem> menuItems = new ArrayList<>();
    public PancakeHouseMenu() {
        addItem("K&B Pancake Breakfast", "Pancakes with scrambled eggs and toast", true, 2.99);
        addItem("Regular Pancake Breakfast", "Pancakes with fried eggs and sausage", false, 2.99);
        addItem("Blueberry Pancakes", "Pancakes with blueberries", true, 3.49);
        addItem("Waffles", "Waffles with blueberries or strawberries", true, 3.59);
    }
    public void addItem(String name, String description, boolean vegetarian, double price) {
        menuItems.add(new MenuItem(name, description, vegetarian, price));
    }
    public Iterator<MenuItem> createIterator() { return menuItems.iterator(); }
}
