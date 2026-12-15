package leetcode.editor.cn;

import java.util.Arrays;

/**
 * 给定一个非负整数 n，统计从 0 到 n 的每个整数在二进制中有多少个 1。
 * 返回数组的下标 i 代表要统计的整数，ans[i] 代表这个整数的二进制中 1 的个数。
 */
public class CountingBits {
    public static void main(String[] args) {
        Solution solution = new CountingBits().new Solution();
        System.out.println(Arrays.toString(solution.countBits(0))); // [0]，只有数字 0
        System.out.println(Arrays.toString(solution.countBits(2))); // [0, 1, 1]
        System.out.println(Arrays.toString(solution.countBits(5))); // [0, 1, 1, 2, 1, 2]
        System.out.println(Arrays.toString(solution.countBits(8))); // [0, 1, 1, 2, 1, 2, 2, 3, 1]
    }

    // leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        /**
         * 计算 4 和 5 时，有哪些位已经统计过了？把它们的二进制写在一起就能看出来。
         * <pre>
         * 2 的二进制是  10                  有 1 个 1
         * 4 的二进制是 100，在 10 末尾添 0，仍有 1 个 1
         * 5 的二进制是 101，在 10 末尾添 1，共有 2 个 1
         * </pre>
         * 4 和 5 去掉最右边一位后，都剩下二进制的 10，也就是十进制的 2。
         * 这部分有多少个 1，已经记在 ans[2] 里了。只需再看去掉的那一位是否为 1。
         * <p>
         * 对任意正整数 i，去掉二进制的最后一位相当于除以 2 取整数商，最后一位就是余数。
         * 偶数的余数是 0，奇数的余数是 1，因此可以统一写成 ans[i] = ans[i / 2] + i % 2。
         * 这种利用已算出的小问题答案来求当前答案的方法叫作动态规划。
         * <p>
         * 以 n = 5 为例，从小到大填写数组。每一行只需查一次前面已经算好的结果。
         * <pre>
         * i    二进制    去掉末位后的值    末位    ans[i] 的计算过程
         * 0       0          —             —      初始值为 0
         * 1       1          0             1      ans[0] + 1 = 0 + 1 = 1
         * 2      10          1             0      ans[1] + 0 = 1 + 0 = 1
         * 3      11          1             1      ans[1] + 1 = 1 + 1 = 2
         * 4     100          2             0      ans[2] + 0 = 1 + 0 = 1
         * 5     101          2             1      ans[2] + 1 = 1 + 1 = 2
         * </pre>
         * 只扫描一遍，每个数的计算耗时为 O(1)，总时间复杂度为 O(n)。
         * 返回数组占用 O(n) 空间，除此之外只用到几个整数，额外空间复杂度为 O(1)。
         */
        public int[] countBits(int n) {
            // 从 0 到 n 包含两个端点，共有 n + 1 个数。Java 的 int 数组默认填充 0，
            // 正好满足 ans[0] = 0。若 n 为 0，循环会直接跳过，返回 [0]。
            int[] ans = new int[n + 1];
            for (int i = 1; i <= n; i++) {
                // 右移一位，去掉最右边的二进制位。对于正整数，i >> 1 等于 i / 2。
                // 例如 5 的二进制 101 右移后变成 10，即 2。由于 2 < 5，ans[2] 已经算好。
                int half = i >> 1;

                // 按位与要求对应的两位都是 1，结果的那一位才是 1。
                // 数字 1 只有最低位是 1，所以和它做按位与，只会保留 i 的最低位。
                // 例如二进制的 100 & 001 = 000，而 101 & 001 = 001。
                int lastBit = i & 1;

                // half 是数组下标，ans[half] 才是前面那些位中 1 的个数。
                ans[i] = ans[half] + lastBit;
            }
            return ans;
        }
    }
    // leetcode submit region end(Prohibit modification and deletion)
}
