package leetcode.editor.cn;

/**
 * 给定一个整数 n，判断它能否写成 4 的整数次幂。
 * 4 的负整数次幂都是分数，因此只需考虑 4⁰、4¹、4²、4³……也就是 1、4、16、64……
 */
public class PowerOfFour {
    public static void main(String[] args) {
        Solution solution = new PowerOfFour().new Solution();
        System.out.println(solution.isPowerOfFour(16)); // true，16 = 4²
        System.out.println(solution.isPowerOfFour(5));  // false，二进制 101 中有两个 1
        System.out.println(solution.isPowerOfFour(1));  // true，1 = 4⁰，唯一的 1 在第 0 位
        System.out.println(solution.isPowerOfFour(8));  // false，二进制 1000 中的 1 在第 3 位
        System.out.println(solution.isPowerOfFour(0));  // false，0 的二进制中没有 1
        System.out.println(solution.isPowerOfFour(-4)); // false，4 的幂一定为正数
        System.out.println(solution.isPowerOfFour(1_073_741_824)); // true，4¹⁵ 是 int 范围内最大的 4 的幂
        System.out.println(solution.isPowerOfFour(Integer.MAX_VALUE)); // false，二进制中有 31 个 1
    }

    // leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        // 最右边记作第 0 位，向左依次编号。这个掩码在第 0、2、4、6……30 位上为 1，其余位为 0。
        // 一个十六进制数字 5 对应二进制 0101，连续写 8 个 5 就能覆盖 int 的全部 32 位。
        private static final int EVEN_BIT_MASK = 0x5555_5555;

        /**
         * 第 326 题可以用最大的 3 的幂除以 n 来判断，这里为什么不能照搬？
         * 因为 4 可以拆成 2 × 2，它的幂还会有 2、8 这样的因数。例如 16 ÷ 8 = 2，
         * 虽然能整除，但 8 介于 4 和 16 之间，无法写成 4 的整数次幂。
         * <p>
         * 把每个 4 拆成两个 2，就能看出 4 的 k 次幂等于 2 的 2k 次幂。例如 4³ = 2⁶ = 64。
         * 在二进制里，1 每乘一次 2 就向左移动一位，每乘一次 4 就向左移动两位。
         * <pre>
         * 十进制    二进制    唯一的 1 所在的位置（最右边是第 0 位）
         *    1     00001    第 0 位，1  = 4⁰
         *    2     00010    第 1 位
         *    4     00100    第 2 位，4  = 4¹
         *    8     01000    第 3 位
         *   16     10000    第 4 位，16 = 4²
         * </pre>
         * 因此，一个正整数是 4 的幂，当且仅当它的二进制中恰好有一个 1，且这个 1 在偶数位。
         * 下面分两步检查这两个条件，无需循环或递归，时间复杂度和额外空间复杂度都是 O(1)。
         */
        public boolean isPowerOfFour(int n) {
            // 先排除负数和 0。虽然 0 & (0 - 1) 也等于 0，但 0 的二进制中一个 1 都没有。
            if (n <= 0) {
                return false;
            }

            // 第一步，判断二进制中是否恰好有一个 1。
            // 正整数减 1 时，最右边的 1 变成 0，它右边的 0 全变成 1，左边各位保持不变。
            // 按位与只保留两个数中同一位置都为 1 的位，所以 n & (n - 1) 正好清除最右边的 1。
            //  5 = 00101， 5 - 1 = 00100，按位与得到 00100，还剩一个 1，排除。
            //  8 = 01000， 8 - 1 = 00111，按位与得到 00000，继续检查这个 1 的位置。
            if ((n & (n - 1)) != 0) {
                return false;
            }

            // 第二步，用掩码只保留偶数位。下面只写出最低 5 位，方便和上表对照。
            //  8 的二进制为 01000，01000 & 10101 = 00000，第 3 位被清除，返回 false。
            // 16 的二进制为 10000，10000 & 10101 = 10000，第 4 位被保留，返回 true。
            // 结果只要非 0 就说明那个 1 被保留了，例如 16 在这里得到的结果仍然是 16。
            return (n & EVEN_BIT_MASK) != 0;
        }
    }
    // leetcode submit region end(Prohibit modification and deletion)
}
