package visitor;

import java.util.*;

public class VegetarianVisitor implements MenuVisitor {
    public void visit(Menu menu) { for (MenuComponent child : menu.getChildren()) { child.accept(this); } }
    public void visit(MenuItem item) { if (item.isVegetarian()) { System.out.println(item.getName()); } }
}
