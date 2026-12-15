package leetcode.editor.cn;

/**
 * 给定一个整数 n，判断它能否写成 3 的整数次幂。
 * 3 的负整数次幂都是分数，所以只需考虑 3⁰、3¹、3²、3³……也就是 1、3、9、27……
 */
public class PowerOfThree {
    public static void main(String[] args) {
        // [326]3 的幂
        Solution solution = new PowerOfThree().new Solution();
        System.out.println(solution.isPowerOfThree(27));  // true，27 = 3³
        System.out.println(solution.isPowerOfThree(0));   // false，3 的任何整数次幂都大于 0
        System.out.println(solution.isPowerOfThree(9));   // true，9 = 3²
        System.out.println(solution.isPowerOfThree(45));  // false，45 = 3 × 3 × 5，多了一个质因数 5
        System.out.println(solution.isPowerOfThree(1));   // true，1 = 3⁰
        System.out.println(solution.isPowerOfThree(-3));  // false，负数也要排除
        System.out.println(solution.isPowerOfThree(1_162_261_467)); // true，int 范围内最大的 3 的幂
        System.out.println(solution.isPowerOfThree(Integer.MAX_VALUE)); // false，介于 3¹⁹ 和 3²⁰ 之间
    }

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        // 从 1 开始每次乘以 3，乘 19 次得到 1,162,261,467，再乘一次就会得到 3,486,784,401。
        // Java 的 int 最大值是 2,147,483,647，恰好能存下 3¹⁹，存不下 3²⁰。
        private static final int MAX_POWER_OF_THREE = 1_162_261_467;

        /**
         * 只看 n 除以 3 的余数，能区分 27 和 45 吗？
         * 两者除以 3 的余数都是 0，但把它们拆成质数相乘，就能看出区别。
         * <pre>
         * 27 = 3 × 3 × 3
         * 45 = 3 × 3 × 5
         * </pre>
         * 如果每次能整除就除以 3，27 会依次变成 9、3、1，45 则会变成 15、5，最后剩下一个 5。
         * 为了满足进阶要求，省去反复做除法的过程，可以换个方向，看看哪些正整数能整除 3¹⁹。
         * <p>
         * 先用较小的 3³ 举例。把 27 写成 3 × 3 × 3，取出其中几个 3 相乘，
         * 剩下的 3 相乘就是商。取 0 个时，乘积按定义是 1。
         * <pre>
         * 取 0 个 3，因数是 3⁰ =  1，商是 27 ÷  1 = 27
         * 取 1 个 3，因数是 3¹ =  3，商是 27 ÷  3 =  9
         * 取 2 个 3，因数是 3² =  9，商是 27 ÷  9 =  3
         * 取 3 个 3，因数是 3³ = 27，商是 27 ÷ 27 =  1
         * </pre>
         * 因为 3 是质数，无法再拆成更小的质因数，所以这就列出了 27 的全部正因数。
         * 同理，3¹⁹ 的正因数恰好是 3⁰ 到 3¹⁹，覆盖了 int 范围内所有的 3 的幂。
         * 例如 3¹⁹ ÷ 27 = 3¹⁶，能整除。而 45 还含有质因数 5，3¹⁹ 中没有 5，除以 45 就会有余数。
         * <p>
         * 只需做常数次比较和至多一次取余，时间复杂度为 O(1)，额外空间复杂度为 O(1)。
         */
        public boolean isPowerOfThree(int n) {
            // 先判断 n > 0。负数也可能整除 3¹⁹，例如 -3，但 3 的幂一定是正数。
            // && 会短路，左边为 false 时不再计算右边，因此 n 为 0 时也不会对 0 取余。
            // % 求的是余数。要检查 n 能否整除 3¹⁹，所以把 3¹⁹ 放在左边，n 放在右边。
            return n > 0 && MAX_POWER_OF_THREE % n == 0;
        }
    }
    //leetcode submit region end(Prohibit modification and deletion)
}
