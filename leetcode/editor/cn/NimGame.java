package leetcode.editor.cn;

/**
 * 桌上有 n 块石头，你和朋友轮流拿，每次必须拿 1、2 或 3 块，拿走最后一块的人获胜。
 * 你先拿，双方都会选择对自己最有利的拿法。判断你能否保证获胜。
 */
public class NimGame {
    public static void main(String[] args) {
        Solution solution = new NimGame().new Solution();
        System.out.println(solution.canWinNim(1));  // true，直接拿走最后一块
        System.out.println(solution.canWinNim(2));  // true，一次拿完两块
        System.out.println(solution.canWinNim(3));  // true，一次正好能拿三块
        System.out.println(solution.canWinNim(4));  // false，无论拿几块，朋友都能一次拿完
        System.out.println(solution.canWinNim(5));  // true，先拿 1 块，留给朋友 4 块
        System.out.println(solution.canWinNim(8));  // false，朋友总能让你下一次面对 4 块
        System.out.println(solution.canWinNim(10)); // true，先拿 2 块，留给朋友 8 块
    }

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        /**
         * 先看最小的必输局面。这里的“必输”指轮到你拿时，无论你怎么选，朋友都有办法赢。
         * 剩 1、2、3 块时，你都能一次拿完。剩 4 块时，把你能选的三种拿法列出来：
         * <pre>
         * 你拿 1 块 → 剩 3 块 → 朋友拿 3 块获胜
         * 你拿 2 块 → 剩 2 块 → 朋友拿 2 块获胜
         * 你拿 3 块 → 剩 1 块 → 朋友拿 1 块获胜
         * </pre>
         * 为什么 8、12、16 块时也是你必输？
         * 你拿走 x 块后，朋友就拿 4 - x 块。因为 x 只能是 1、2、3，朋友也一定能合法地拿 3、2、1 块。
         * 这样每次两人各拿一次，石头就恰好减少 4 块。假设开局有 12 块，
         * 轮到你时就会依次剩下 12、8、4 块。最后 4 块仍然由你先拿，朋友拿走最后一块。
         *
         * 如果开局数量除以 4 有余数，你就可以把这个策略用在自己身上。
         * 先拿走余数那么多块。余数只可能是 1、2、3，刚好都能拿。
         * 如果这一步已经拿完，你直接获胜。否则，轮到朋友时，剩下的数量就是 4 的倍数。
         * 此后朋友每次拿 x 块，你就拿 4 - x 块，直到你拿走最后一块。
         */
        public boolean canWinNim(int n) {
            // 以 n = 10 为例，10 % 4 = 2，所以你先拿 2 块，剩下 8 块给朋友。
            // 假设朋友拿 3 块，你就拿 1 块，剩下 8 - 3 - 1 = 4 块，又轮到朋友。
            // 假设朋友拿 2 块，你就拿 2 块，剩下 4 - 2 - 2 = 0 块，你赢了。
            // 即使朋友换一种拿法，你也能按同样的规则把两人拿走的数量凑成 4。

            // % 取的是除法的余数。余数为 0 时，你一开始就处于必输局面，返回 false。
            // 余数非 0 时，你有必胜的第一步，返回 true。题目只要求判断胜负，无需模拟每一轮。
            // 仅做一次取余和一次比较，时间复杂度为 O(1)，额外空间复杂度为 O(1)。
            return n % 4 != 0;
        }
    }
    //leetcode submit region end(Prohibit modification and deletion)
}
