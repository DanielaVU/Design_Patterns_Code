package visitor;

import java.util.*;

public class MenuItem implements MenuComponent {
    private final String name;
    private final double price;
    private final boolean vegetarian;
    public MenuItem(String name, double price, boolean vegetarian) {
        this.name = name; this.price = price; this.vegetarian = vegetarian;
    }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public boolean isVegetarian() { return vegetarian; }
    public void accept(MenuVisitor visitor) { visitor.visit(this); }
}
