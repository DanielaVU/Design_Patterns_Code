package iterator;

import java.util.*;

public class BreadthFirstIterator implements Iterator<TreeNode> {
    private final Queue<TreeNode> queue = new ArrayDeque<>();
    public BreadthFirstIterator(TreeNode root) { if (root != null) { queue.add(root); } }
    public boolean hasNext() { return !queue.isEmpty(); }
    public TreeNode next() {
        if (!hasNext()) { throw new NoSuchElementException(); }
        TreeNode node = queue.remove(); queue.addAll(node.children); return node;
    }
}
