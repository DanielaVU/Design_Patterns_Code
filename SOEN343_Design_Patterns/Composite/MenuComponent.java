package composite;

import java.util.ArrayList;
import java.util.List;

public abstract class MenuComponent {
    public void add(MenuComponent component) { throw new UnsupportedOperationException(); }
    public void remove(MenuComponent component) { throw new UnsupportedOperationException(); }
    public MenuComponent getChild(int index) { throw new UnsupportedOperationException(); }
    public String getName() { throw new UnsupportedOperationException(); }
    public String getDescription() { throw new UnsupportedOperationException(); }
    public double getPrice() { throw new UnsupportedOperationException(); }
    public boolean isVegetarian() { throw new UnsupportedOperationException(); }
    public abstract void print();
}
