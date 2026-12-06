package visitor;

import java.util.*;

public interface MenuVisitor {
    void visit(Menu menu);
    void visit(MenuItem item);
}
