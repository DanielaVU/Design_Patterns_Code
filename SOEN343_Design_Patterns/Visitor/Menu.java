package visitor;

import java.util.*;

public class Menu implements MenuComponent {
    private final String name;
    private final List<MenuComponent> children = new ArrayList<>();
    public Menu(String name) { this.name = name; }
    public String getName() { return name; }
    public void add(MenuComponent component) { children.add(component); }
    public List<MenuComponent> getChildren() { return Collections.unmodifiableList(children); }
    public void accept(MenuVisitor visitor) { visitor.visit(this); }
}
