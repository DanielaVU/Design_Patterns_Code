package iterator;

import java.util.*;

public class DepthFirstIterator implements Iterator<TreeNode> {
    private final Deque<TreeNode> stack = new ArrayDeque<>();
    public DepthFirstIterator(TreeNode root) { if (root != null) { stack.push(root); } }
    public boolean hasNext() { return !stack.isEmpty(); }
    public TreeNode next() {
        if (!hasNext()) { throw new NoSuchElementException(); }
        TreeNode node = stack.pop();
        for (int i = node.children.size() - 1; i >= 0; i--) { stack.push(node.children.get(i)); }
        return node;
    }
}
