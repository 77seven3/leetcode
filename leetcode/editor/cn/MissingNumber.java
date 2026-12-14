package leetcode.editor.cn;

/**
 * 数组 nums 的长度为 n，其中的数字互不相同，取值范围为 [0, n]。
 * 从 0 到 n 一共有 n + 1 个整数，找出数组中缺少的那一个。
 */
public class MissingNumber {
    public static void main(String[] args) {
        Solution solution = new MissingNumber().new Solution();
        System.out.println(solution.missingNumber(new int[]{3, 0, 1})); // 2
        System.out.println(solution.missingNumber(new int[]{0, 1}));    // 2，缺少最大值 n
        System.out.println(solution.missingNumber(new int[]{9, 6, 4, 2, 3, 5, 7, 0, 1})); // 8
        System.out.println(solution.missingNumber(new int[]{1}));       // 0，缺少最小值 0
    }

    // leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        /**
         * 用 0 到 n 的完整总和减去数组中所有数字的和，差值就是缺失的数字。
         * 只遍历数组一次，时间复杂度为 O(n)。只用几个整型变量，额外空间复杂度为 O(1)。
         */
        public int missingNumber(int[] nums) {
            // n 是数组长度，也是题目规定的取值上限。即使 n 本身缺失，也要把它算进总和。
            int n = nums.length;

            // 把 0 + 1 + ... + n 正着写一遍，再倒着写一遍，上下对应的两个数之和都是 n。
            // 一共有 n + 1 对，所以两遍的总和是 n * (n + 1)，除以 2 就得到一遍的总和。
            // 题目规定 n 最大为 10000，乘积最大为 100010000，在 int 范围内。
            int expectedSum = n * (n + 1) / 2;

            int actualSum = 0;
            for (int num : nums) {
                actualSum += num;
            }

            // 数组中每个数都只出现一次，相减时恰好抵消，剩下的就是缺失的数。
            // 例如 [3, 0, 1] 中，(0 + 1 + 2 + 3) - (3 + 0 + 1) = 6 - 4 = 2。
            return expectedSum - actualSum;
        }
    }
    // leetcode submit region end(Prohibit modification and deletion)
}
