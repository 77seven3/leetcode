package leetcode.editor.cn;

/**
 * 给定字符数组 s，原地反转所有字符的顺序，只能使用 O(1) 的额外空间。
 * 方法没有返回值，调用结束后，直接从原数组 s 中读取结果。
 */
public class ReverseString {
    public static void main(String[] args) {
        Solution solution = new ReverseString().new Solution();

        char[] odd = "hello".toCharArray();
        solution.reverseString(odd);
        System.out.println(odd); // olleh，正中间的 l 保持不动

        char[] even = "Hannah".toCharArray();
        solution.reverseString(even);
        System.out.println(even); // hannaH，首尾的 H 和 h 互换位置

        char[] pair = {'a', 'b'};
        solution.reverseString(pair);
        System.out.println(pair); // ba，两个字符只需交换一次

        char[] single = {'x'};
        solution.reverseString(single);
        System.out.println(single); // x，只有一个字符，无需交换
    }

    // leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        /**
         * 反转后，原来从左数第一个字符要排在最右边，第二个字符要排在倒数第二位，以此类推。
         * 数组长度为 n，下标从 0 开始，所以下标 i 和 n - 1 - i 处的字符正好要互换位置。
         * 用 left 和 right 分别指向这两个位置，每交换一对，左右两端就各有一个字符到达最终位置。
         * <pre>
         * 下标             0  1  2  3  4
         * 初始数组         h  e  l  l  o
         * 交换 0 和 4      o  e  l  l  h
         * 交换 1 和 3      o  l  l  e  h
         * </pre>
         * 此时两个指针都指向下标 2。这个 l 从左数和从右数都是第三个，反转后位置不变。
         * 如果让两个指针越过中点，再交换下标 3 和 1 处的字符，就会把 e 和 l 换回去，撤销上一步。
         * <p>
         * 每轮处理两个字符，最多交换 n / 2 次（向下取整），时间复杂度为 O(n)。
         * 只用两个下标和一个临时字符，额外空间复杂度为 O(1)。
         */
        public void reverseString(char[] s) {
            int left = 0;
            int right = s.length - 1;

            // 奇数长度时，两个指针在中间相遇。偶数长度时，交换完中间两个字符后，指针交错。
            // 例如 "ab" 交换后，left = 1、right = 0。两种情况都不再有需要交换的字符。
            while (left < right) {
                // 以第一次交换 h 和 o 为例，执行 s[left] = s[right] 后，两端暂时都是 o。
                // 所以要先用 temp 保存原来的 h，才能在下一步把它写到右端。
                char temp = s[left];
                s[left] = s[right];
                s[right] = temp;

                // 两端已经就位，下一轮只处理它们之间的字符。
                left++;
                right--;
            }
        }
    }
    // leetcode submit region end(Prohibit modification and deletion)
}
