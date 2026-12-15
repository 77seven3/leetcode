package leetcode.editor.cn;

/**
 * 给定一个不会再修改的整数数组，多次查询下标 left 到 right 之间的元素之和。
 * 两个端点都要计入。例如查询 [2, 5]，要把下标为 2、3、4、5 的四个元素相加。
 */
public class RangeSumQueryImmutable {
    public static void main(String[] args) {
        int[] nums = {-2, 0, 3, -5, 2, -1};
        NumArray numArray = new RangeSumQueryImmutable().new NumArray(nums);

        // 只在创建对象时计算一次前缀和，下面的查询都复用同一个对象。
        System.out.println(numArray.sumRange(0, 2)); //  1 = -2 + 0 + 3
        System.out.println(numArray.sumRange(2, 5)); // -1 = 3 + (-5) + 2 + (-1)
        System.out.println(numArray.sumRange(0, 5)); // -3，查询整个数组
        System.out.println(numArray.sumRange(3, 3)); // -5，左右端点相同时，只取 nums[3]
    }

    // leetcode submit region begin(Prohibit modification and deletion)
    class NumArray {
        // prefixSum[k] 表示原数组前 k 个元素的和。这里的 k 表示元素个数。
        // 例如前 2 个元素是 nums[0] 和 nums[1]，所以 prefixSum[2] 还没有加上 nums[2]。
        private final int[] prefixSum;

        /**
         * 同一个数组最多会被查询 10000 次。若每次都从 left 加到 right，
         * 那么查询 [0, 2] 和 [0, 5] 时，前 3 个元素就会被重复累加。
         * 由于数组不会改变，可以提前算好从开头到各个位置的累加和，供后续查询使用。
         * <p>
         * 以 nums = [-2, 0, 3, -5, 2, -1] 为例，每一列都在前一列的基础上多加一个数。
         * <pre>
         * 前 k 个元素       0     1     2     3     4     5     6
         * 本次加入的数      无    -2     0     3    -5     2    -1
         * prefixSum[k]     0    -2    -2     1    -4    -2    -3
         * </pre>
         * 设数组长度为 n，构造时遍历一次数组，时间复杂度为 O(n)，额外空间复杂度为 O(n)。
         */
        public NumArray(int[] nums) {
            // 从“前 0 个”到“前 n 个”一共有 n + 1 种长度，因此要多开一个位置。
            // Java 的 int 数组默认填充 0，正好表示 prefixSum[0] = 0，即一个元素也没取。
            prefixSum = new int[nums.length + 1];
            for (int i = 0; i < nums.length; i++) {
                // 已知前 i 个元素的和，再加上下标为 i 的元素，就得到前 i + 1 个元素的和。
                // 例如 i = 2 时，prefixSum[3] = prefixSum[2] + nums[2] = -2 + 3 = 1。
                prefixSum[i + 1] = prefixSum[i] + nums[i];
            }
        }

        /**
         * 以查询 [2, 5] 为例，把两段前缀和展开，就能看出哪些元素会被抵消。
         * <pre>
         * prefixSum[6] = (-2 + 0) + 3 + (-5) + 2 + (-1) = -3
         * prefixSum[2] = (-2 + 0)                       = -2
         * 两者相减后剩下              3 + (-5) + 2 + (-1) = -1
         * </pre>
         * 左边被减掉的部分本身可以是负数。本例的计算结果为 -3 - (-2) = -1。
         * 每次查询只读取两个前缀和并做一次减法，时间复杂度和额外空间复杂度都是 O(1)。
         */
        public int sumRange(int left, int right) {
            // 第一步，取到右端点。下标从 0 开始，包含 nums[right] 就要取前 right + 1 个元素。
            // 第二步，减去左端点之前的元素。它们的下标从 0 到 left - 1，恰好有 left 个。
            // 当 left = 0 时，减去的就是 prefixSum[0]，也就是 0，因此无需单独处理。
            return prefixSum[right + 1] - prefixSum[left];
        }
    }
    // leetcode submit region end(Prohibit modification and deletion)
}
