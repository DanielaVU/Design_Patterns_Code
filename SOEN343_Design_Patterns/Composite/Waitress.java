package composite;

import java.util.ArrayList;
import java.util.List;

public class Waitress {
    private final MenuComponent allMenus;
    public Waitress(MenuComponent allMenus) { this.allMenus = allMenus; }
    public void printMenu() { allMenus.print(); }
}
