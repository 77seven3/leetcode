package leetcode.editor.cn;

import java.util.Arrays;

/**
 * 求两个数组的交集，允许结果中出现重复数字，顺序不限。
 * 如果一个数字在两个数组中分别出现了 2 次和 3 次，就能配成 2 对，结果中保留 2 个。
 */
public class IntersectionOfTwoArraysIi {
    public static void main(String[] args) {
        Solution solution = new IntersectionOfTwoArraysIi().new Solution();
        System.out.println(Arrays.toString(solution.intersect(
                new int[]{1, 2, 2, 1}, new int[]{2, 2}))); // [2, 2]，两个 2 都能配对
        System.out.println(Arrays.toString(solution.intersect(
                new int[]{4, 9, 5}, new int[]{9, 4, 9, 8, 4}))); // [9, 4]，与 [4, 9] 都符合题意
        System.out.println(Arrays.toString(solution.intersect(
                new int[]{1, 2, 2, 1}, new int[]{2, 2, 2, 1}))); // [2, 2, 1]，第三个 2 无法配对
        System.out.println(Arrays.toString(solution.intersect(
                new int[]{0, 1000, 0}, new int[]{1000, 0, 0, 0}))); // [1000, 0, 0]，两个端点都能作为下标
        System.out.println(Arrays.toString(solution.intersect(
                new int[]{1, 1}, new int[]{2, 2}))); // []，没有共同的数字
    }

    // leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        /**
         * 第 349 题里，一个数字输出一次就可以清除标记。这一题里，第一次输出 2 之后，
         * 还要知道 nums1 中剩下几个 2 可以配对。用 remaining[x] 记录数字 x 还剩几次可用。
         * <p>
         * 以 nums1 = [1, 2, 2, 1]、nums2 = [2, 2, 2, 1] 为例，先统计 nums1，再依次读取 nums2。
         * <pre>
         * 读到的数    remaining[1]    remaining[2]    当前结果
         * 初始             2               2          []
         *   2              2               1          [2]
         *   2              2               0          [2, 2]
         *   2              2               0          [2, 2]       第三个 2 找不到配对，跳过
         *   1              1               0          [2, 2, 1]
         * </pre>
         * nums1 里还剩一个 1，但 nums2 已经读完了。每配成一对，两个数组就各用掉一个相同的数。
         * 因此，无论哪边先用完，输出次数都恰好等于这个数在两边出现次数的较小值。
         * <p>
         * 设数组长度分别为 m 和 n。各扫描一次，再复制有效结果，总时间复杂度为 O(m + n)。
         * 计数数组长度固定为 1001，临时结果数组需要 O(min(m, n)) 的额外空间。
         * <p>
         * 进阶思考
         * <ol>
         *   <li>两个数组都已升序排列时，用两个指针分别从头扫描。值相等就输出并同时前进，
         *       否则只移动值较小的指针，因为另一个数组后面的值只会更大或相等。</li>
         *   <li>nums1 较短时，先统计 nums1，再扫描 nums2。若值域很大而改用 HashMap，
         *       统计较短数组可以限制键的数量。本题的计数数组大小只取决于值域。</li>
         *   <li>nums2 在磁盘上时，先统计 nums1，再分块读取 nums2。各块共用同一个计数数组，
         *       这样前一块已配对的数字就不会被重复使用。结果也可以边匹配边写出。</li>
         * </ol>
         */
        public int[] intersect(int[] nums1, int[] nums2) {
            // 数字范围是 0 到 1000，包含两个端点。用数字作下标，数组默认的 0 表示从未出现。
            int[] remaining = new int[1001];
            for (int num : nums1) {
                remaining[num]++;
            }

            // 每一对都需要两个数组各提供一个元素，最多能配成较短数组长度那么多对。
            int[] result = new int[Math.min(nums1.length, nums2.length)];
            int size = 0;
            for (int num : nums2) {
                // 次数为 0 时，这个数字可能从未出现过，也可能已经全部配完了。
                if (remaining[num] > 0) {
                    result[size] = num;
                    size++;
                    // 这次只用掉一个 num，剩下的还能和后面相同的数字配对。
                    remaining[num]--;
                }
            }

            // 0 也可能是有效结果。按实际配对数截取，size 为 0 时返回空数组。
            return Arrays.copyOf(result, size);
        }
    }
    // leetcode submit region end(Prohibit modification and deletion)
}
