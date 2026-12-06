package iterator;

import java.util.*;

public class TreeNode {
    final String value;
    final List<TreeNode> children = new ArrayList<>();
    public TreeNode(String value, TreeNode... children) { this.value = value; this.children.addAll(Arrays.asList(children)); }
}
