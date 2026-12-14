// [263]丑数
package leetcode.editor.cn;

/**
 * 给定一个整数 n，判断它是否为丑数。
 * 丑数是质因数只可能为 2、3、5 的正整数，允许其中某些质因数不出现。
 */
public class UglyNumber {
    public static void main(String[] args) {
        Solution solution = new UglyNumber().new Solution();
        System.out.println(solution.isUgly(6));   // true，6 = 2 × 3
        System.out.println(solution.isUgly(1));   // true，1 没有质因数
        System.out.println(solution.isUgly(14));  // false，14 含有质因数 7
        System.out.println(solution.isUgly(60));  // true，60 = 2 × 2 × 3 × 5
        System.out.println(solution.isUgly(61));  // true，60 = 2 × 2 × 3 × 5
        System.out.println(solution.isUgly(0));   // false，0 不是正整数
        System.out.println(solution.isUgly(-6));  // false，负数不是丑数
    }

    // leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        /**
         * 丑数都能写成 2^a × 3^b × 5^c，其中 a、b、c 都是非负整数。
         * 把这三种质因数全部除尽，就能判断原数是否还含有其他质因数。
         * 每次成功相除，n 至少减半，因此时间复杂度为 O(log n)，额外空间复杂度为 O(1)。
         */
        public boolean isUgly(int n) {
            // 丑数必须是正整数。尤其要先排除 0，因为 0 除以任何非零数仍为 0，
            // 进入下面的循环后，取余结果会一直为 0，导致循环无法结束。
            if (n <= 0) {
                return false;
            }

            // 同一个质因数可能出现多次，所以要用 while 一直除到不能整除为止。
            // 例如 60 连续除以两次 2 得到 15，再除以 3 得到 5，最后除以 5 得到 1。
            for (int factor : new int[]{2, 3, 5}) {
                while (n % factor == 0) {
                    n /= factor;
                }
            }

            // 剩下 1 说明没有其他质因数。输入本身为 1 时，三个循环条件都不成立，也返回 true。
            // 若剩余值大于 1，它一定含有其他质因数，例如 14 除以 2 后还剩 7。
            return n == 1;
        }
    }
    // leetcode submit region end(Prohibit modification and deletion)
}
