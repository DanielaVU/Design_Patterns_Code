package visitor;

import java.util.*;

public interface MenuComponent {
    void accept(MenuVisitor visitor);
}
