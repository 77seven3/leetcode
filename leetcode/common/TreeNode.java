package leetcode.common;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Queue;
import java.util.Set;

/** 本地题解共用的二叉树节点，字段和构造器与 LeetCode 保持一致。 */
public class TreeNode {
    public int val;
    public TreeNode left;
    public TreeNode right;

    public TreeNode() {
    }

    public TreeNode(int val) {
        this.val = val;
    }

    public TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }

    /** 按 LeetCode 的层序格式建树，例如 (1, null, 2, 3)。 */
    public static TreeNode fromLevelOrder(Integer... values) {
        if (values == null || values.length == 0) {
            return null;
        }
        TreeNode root = values[0] == null ? null : new TreeNode(values[0]);
        Queue<TreeNode> parents = new ArrayDeque<>();
        if (root != null) {
            parents.offer(root);
        }
        int index = 1;
        while (!parents.isEmpty() && index < values.length) {
            TreeNode parent = parents.remove();
            Integer leftValue = values[index++];
            if (leftValue != null) {
                parent.left = new TreeNode(leftValue);
                parents.offer(parent.left);
            }
            if (index < values.length) {
                Integer rightValue = values[index++];
                if (rightValue != null) {
                    parent.right = new TreeNode(rightValue);
                    parents.offer(parent.right);
                }
            }
        }
        // 允许多余的末尾 null，但不能悄悄丢掉没有父节点的值。
        while (index < values.length) {
            if (values[index++] != null) {
                throw new IllegalArgumentException("Node value has no parent in level-order input");
            }
        }
        return root;
    }

    /** 转为层序数组，保留内部 null 并去掉末尾 null；空树返回空数组。 */
    public static Integer[] toLevelOrder(TreeNode root) {
        if (root == null) {
            return new Integer[0];
        }
        List<Integer> values = new ArrayList<>();
        Queue<TreeNode> parents = new ArrayDeque<>();
        Set<TreeNode> visited = Collections.newSetFromMap(new IdentityHashMap<TreeNode, Boolean>());
        values.add(root.val);
        parents.offer(root);
        visited.add(root);
        while (!parents.isEmpty()) {
            TreeNode parent = parents.remove();
            values.add(parent.left == null ? null : parent.left.val);
            values.add(parent.right == null ? null : parent.right.val);
            if (parent.left != null) {
                enqueueChild(parent.left, parents, visited);
            }
            if (parent.right != null) {
                enqueueChild(parent.right, parents, visited);
            }
        }
        int length = values.size();
        while (length > 0 && values.get(length - 1) == null) {
            length--;
        }
        return values.subList(0, length).toArray(new Integer[0]);
    }

    private static void enqueueChild(TreeNode child, Queue<TreeNode> parents, Set<TreeNode> visited) {
        if (!visited.add(child)) {
            throw new IllegalArgumentException("A binary tree cannot contain cycles or shared child nodes");
        }
        parents.offer(child);
    }
}
