package leetcode.editor.cn;

import leetcode.common.TreeNode;

import java.util.ArrayList;
import java.util.List;

/**
 * 给定二叉树的根节点，按任意顺序返回所有从根节点到叶子节点的路径。
 * 叶子节点没有左、右子节点，路径中相邻的节点值用 -> 连接。
 * 树中有 1 到 100 个节点，每个节点的值在 -100 到 100 之间。
 */
public class BinaryTreePaths {
    public static void main(String[] args) {
        Solution solution = new BinaryTreePaths().new Solution();

        // 节点 2 还有右孩子 5，所以路径不能在 2 处结束。
        TreeNode root = TreeNode.fromLevelOrder(1, 2, 3, null, 5);
        System.out.println(solution.binaryTreePaths(root)); // [1->2->5, 1->3]

        // 根节点本身就是叶子节点，路径中没有箭头。
        System.out.println(solution.binaryTreePaths(new TreeNode(1))); // [1]
    }

    // leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        /**
         * 深度优先遍历整棵树。各分支共用一个 StringBuilder，只在到达叶子时复制完整路径。
         * 设 n 为节点数，h 为树高，L 为所有结果字符串的总长度。
         * 每个节点访问一次，复制结果共需 O(L) 时间，因此总时间复杂度为 O(n + L)。
         * 不计返回结果，递归栈和当前路径占用的辅助空间为 O(h)。
         */
        public List<String> binaryTreePaths(TreeNode root) {
            List<String> paths = new ArrayList<>();
            dfs(root, new StringBuilder(), paths);
            return paths;
        }

        private void dfs(TreeNode node, StringBuilder path, List<String> paths) {
            if (node == null) {
                return;
            }

            // 进入本层时，path 只包含从根到父节点的路径。先记住长度，方便返回时恢复。
            // 节点值可能是负数或多位数，不能假设每次只追加一个字符。
            int previousLength = path.length();
            if (previousLength > 0) {
                path.append("->");
            }
            path.append(node.val);

            if (node.left == null && node.right == null) {
                // 只有左右孩子都为空才到达叶子。toString() 保存独立的字符串，
                // 后续回溯修改 path 时，已经保存的路径不会改变。
                paths.add(path.toString());
            } else {
                dfs(node.left, path, paths);
                dfs(node.right, path, paths);
            }

            // 无论当前节点是否为叶子，离开本层时都要撤销本层追加的箭头和节点值。
            // 例如保存 1->2->5 后，退出节点 5 恢复为 1->2，退出节点 2 恢复为 1，
            // 此时再访问根的右孩子 3，就能得到 1->3。
            path.setLength(previousLength);
        }
    }
    // leetcode submit region end(Prohibit modification and deletion)
}
