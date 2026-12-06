package composite;

import java.util.ArrayList;
import java.util.List;

public class MenuItem extends MenuComponent {
    private final String name;
    private final String description;
    private final boolean vegetarian;
    private final double price;
    public MenuItem(String name, String description, boolean vegetarian, double price) {
        this.name = name; this.description = description; this.vegetarian = vegetarian; this.price = price;
    }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public double getPrice() { return price; }
    public boolean isVegetarian() { return vegetarian; }
    public void print() {
        System.out.printf("  %s%s, $%.2f -- %s%n", name, vegetarian ? " (v)" : "", price, description);
    }
}
