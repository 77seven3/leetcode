package leetcode.editor.cn;

import java.util.Arrays;

/**
 * 找出在 nums1 和 nums2 中都出现过的数字。每个数字只返回一次，顺序不限。
 * 例如两个数组中都出现了两次 2，交集里也只保留一个 2。
 */
public class IntersectionOfTwoArrays {
    public static void main(String[] args) {
        Solution solution = new IntersectionOfTwoArrays().new Solution();
        System.out.println(Arrays.toString(solution.intersection(
                new int[]{1, 2, 2, 1}, new int[]{2, 2}))); // [2]，两个数组中都有重复值
        System.out.println(Arrays.toString(solution.intersection(
                new int[]{4, 9, 5}, new int[]{9, 4, 9, 8, 4}))); // [9, 4]，按 nums2 中首次出现的顺序输出
        System.out.println(Arrays.toString(solution.intersection(
                new int[]{1, 2}, new int[]{3, 4}))); // []，没有共同的数字
        System.out.println(Arrays.toString(solution.intersection(
                new int[]{0, 1000, 5}, new int[]{1000, 0, 0}))); // [1000, 0]，0 和 1000 都是有效值
    }

    // leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        /**
         * 遍历 nums2 时，遇到一个数字 x，需要回答两个问题。它在 nums1 中出现过吗？已经输出过吗？
         * 用一个布尔值就能记录这两个条件。available[x] 为 true 表示 x 在 nums1 中出现过，且尚未输出。
         * <p>
         * 以 nums1 = [4, 9, 5] 为例，先把下标 4、9、5 处的标记设为 true，再依次读取 nums2。
         * <pre>
         * 读到的数    仍可输出的数    当前结果    本轮操作
         * 初始        {4, 5, 9}       []          尚未读取 nums2
         *   9         {4, 5}          [9]         写入 9，清除 9 的标记
         *   4         {5}             [9, 4]      写入 4，清除 4 的标记
         *   9         {5}             [9, 4]      9 已经输出过，跳过
         *   8         {5}             [9, 4]      8 在 nums1 中没有出现过，跳过
         *   4         {5}             [9, 4]      4 已经输出过，跳过
         * </pre>
         * 最后 5 的标记仍为 true，因为 nums2 中没有 5，所以它不会进入结果。
         * <p>
         * 设两个数组的长度分别为 m 和 n。各遍历一次，复制结果最多需要 min(m, n) 次操作，
         * 总时间复杂度为 O(m + n)。标记数组长度固定为 1001，临时数组占用 O(min(m, n)) 的额外空间。
         */
        public int[] intersection(int[] nums1, int[] nums2) {
            // 题目允许的数字从 0 到 1000，包含两个端点，所以需要 1001 个位置。
            // 数字本身就是下标。即使 nums1 中有多个 2，也只会把 available[2] 反复设为 true。
            boolean[] available = new boolean[1001];
            for (int num : nums1) {
                available[num] = true;
            }

            // 交集中的每个数都要在两个数组里出现，因此个数最多等于较短数组的长度。
            int[] result = new int[Math.min(nums1.length, nums2.length)];
            int size = 0;
            for (int num : nums2) {
                if (available[num]) {
                    result[size] = num;
                    size++;
                    // 这个数已经写入结果。下次在 nums2 中再遇到它，条件就不成立了。
                    available[num] = false;
                }
            }

            // 例如第二个示例的临时数组是 [9, 4, 0]，只有前 size = 2 个位置写入了结果。
            // 0 本身也可能属于交集，所以要按实际写入的个数截取，不能靠判断末尾是否为 0 来删减。
            return Arrays.copyOf(result, size);
        }
    }
    // leetcode submit region end(Prohibit modification and deletion)
}
