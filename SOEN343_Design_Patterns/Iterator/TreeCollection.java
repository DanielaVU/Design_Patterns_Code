package iterator;

import java.util.*;

public class TreeCollection {
    private final TreeNode root;
    public TreeCollection(TreeNode root) { this.root = root; }
    public Iterator<TreeNode> getDepthIterator() { return new DepthFirstIterator(root); }
    public Iterator<TreeNode> getBreadthIterator() { return new BreadthFirstIterator(root); }
}
