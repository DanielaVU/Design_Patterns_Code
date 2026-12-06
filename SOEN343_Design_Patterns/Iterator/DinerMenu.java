package iterator;

import java.util.*;

public class DinerMenu implements Menu {
    private static final int MAX_ITEMS = 6;
    private final MenuItem[] menuItems = new MenuItem[MAX_ITEMS];
    private int numberOfItems;
    public DinerMenu() {
        addItem("Vegetarian BLT", "Fakin' Bacon with lettuce and tomato", true, 2.99);
        addItem("BLT", "Bacon with lettuce and tomato", false, 2.99);
        addItem("Soup of the day", "Soup with potato salad", false, 3.29);
        addItem("Hot Dog", "Hot dog with sauerkraut and relish", false, 3.05);
        addItem("Steamed Veggies and Brown Rice", "Steamed vegetables over brown rice", true, 3.99);
    }
    public void addItem(String name, String description, boolean vegetarian, double price) {
        if (numberOfItems == MAX_ITEMS) { throw new IllegalStateException("Menu full"); }
        menuItems[numberOfItems++] = new MenuItem(name, description, vegetarian, price);
    }
    public Iterator<MenuItem> createIterator() { return new DinerMenuIterator(menuItems, numberOfItems); }
}
