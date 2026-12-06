package composite;

import java.util.ArrayList;
import java.util.List;

public class Menu extends MenuComponent {
    private final List<MenuComponent> menuComponents = new ArrayList<>();
    private final String name;
    private final String description;
    public Menu(String name, String description) { this.name = name; this.description = description; }
    public void add(MenuComponent component) { menuComponents.add(component); }
    public void remove(MenuComponent component) { menuComponents.remove(component); }
    public MenuComponent getChild(int index) { return menuComponents.get(index); }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public void print() {
        System.out.println("\n" + name + ", " + description);
        for (MenuComponent component : menuComponents) { component.print(); }
    }
}
