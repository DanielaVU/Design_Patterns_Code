package visitor;

import java.util.*;

public class PriceVisitor implements MenuVisitor {
    private double total;
    public void visit(Menu menu) { for (MenuComponent child : menu.getChildren()) { child.accept(this); } }
    public void visit(MenuItem item) { total += item.getPrice(); }
    public double getTotal() { return total; }
}
