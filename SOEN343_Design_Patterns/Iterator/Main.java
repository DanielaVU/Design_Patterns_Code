package iterator;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Menu pancakes = new PancakeHouseMenu(); Menu diner = new DinerMenu();
        new Waitress(pancakes, diner).printMenu();
        Iterator<MenuItem> first = diner.createIterator(); Iterator<MenuItem> second = diner.createIterator();
        first.next();
        if (!second.next().getName().equals("Vegetarian BLT")) { throw new AssertionError("Iterators must be independent"); }
        System.out.println("Enhanced for loop:");
        for (MenuItem item : pancakes) { System.out.println(item.getName()); }
        TreeCollection tree = new TreeCollection(new TreeNode("A", new TreeNode("B", new TreeNode("D")), new TreeNode("C")));
        System.out.print("DFS: "); printTree(tree.getDepthIterator());
        System.out.print("BFS: "); printTree(tree.getBreadthIterator());
    }
    private static void printTree(Iterator<TreeNode> iterator) {
        while (iterator.hasNext()) { System.out.print(iterator.next().value + " "); }
        System.out.println();
    }
}
