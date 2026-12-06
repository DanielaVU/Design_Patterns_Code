package iterator;

import java.util.*;

public class Waitress {
    private final Menu breakfastMenu;
    private final Menu lunchMenu;
    public Waitress(Menu breakfastMenu, Menu lunchMenu) { this.breakfastMenu = breakfastMenu; this.lunchMenu = lunchMenu; }
    public void printMenu() {
        System.out.println("BREAKFAST"); printMenu(breakfastMenu.createIterator());
        System.out.println("LUNCH"); printMenu(lunchMenu.createIterator());
    }
    private void printMenu(Iterator<MenuItem> iterator) {
        while (iterator.hasNext()) {
            MenuItem item = iterator.next();
            System.out.printf("%s, $%.2f -- %s%n", item.getName(), item.getPrice(), item.getDescription());
        }
    }
}
