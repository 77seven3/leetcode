package leetcode.editor.cn;

/**
 * 只反转字符串中元音字母的顺序，其余字符保持在原来的位置。
 * a、e、i、o、u 的大小写形式都算元音，交换时保留每个字母原本的大小写。
 */
public class ReverseVowelsOfAString {
    public static void main(String[] args) {
        // [345]反转字符串中的元音字母
        Solution solution = new ReverseVowelsOfAString().new Solution();
        System.out.println(solution.reverseVowels("IceCreAm")); // AceCreIm，元音 I e e A 反转为 A e e I
        System.out.println(solution.reverseVowels("leetcode")); // leotcede，最外层的两个 e 相同
        System.out.println(solution.reverseVowels("a-bE!i"));   // i-bE!a，中间的元音 E 和标点都留在原位
        System.out.println(solution.reverseVowels("aEIOu"));    // uOIEa，全是元音时与第 344 题一样
        System.out.println(solution.reverseVowels("cat"));      // cat，只有一个元音
        System.out.println(solution.reverseVowels("rhythm"));   // rhythm，题目规定的元音中没有 y
    }

    // leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        /**
         * 第 344 题直接交换首尾字符。这一题要先从两端向中间找，交换第一个和最后一个元音，
         * 再交换第二个和倒数第二个元音。跳过的辅音、空格和标点始终留在原位。
         * <pre>
         * 下标            0  1  2  3  4  5  6  7
         * 初始字符串       l  e  e  t  c  o  d  e
         * 交换 1 和 7      l  e  e  t  c  o  d  e
         * 交换 2 和 5      l  e  o  t  c  e  d  e
         * </pre>
         * 第一轮左边跳过 l，找到下标 1 的 e，右边下标 7 的 e 正好也是元音。
         * 这两个 e 交换后看起来没有变化，但它们都已就位。接下来只需检查下标 2 到 6。
         * 此时左边的 e 要留着等右边的指针跳过 d，找到 o 后才能交换。
         * <p>
         * 每次循环至少有一个指针向中间移动一步，两个指针都不会回头，时间复杂度为 O(n)。
         * Java 的 String 不可修改，需要一个长度为 n 的字符数组，额外空间复杂度为 O(n)。
         */
        public String reverseVowels(String s) {
            char[] chars = s.toCharArray();
            int left = 0;
            int right = chars.length - 1;

            // 指针相遇时最多剩下一个元音，它在元音序列中居中，反转后仍在原位。
            while (left < right) {
                if (!isVowel(chars[left])) {
                    // 左边的字符无需交换，只移动左指针，避免跳过右边可能出现的元音。
                    left++;
                } else if (!isVowel(chars[right])) {
                    // 左边已经找到元音，固定 left，继续从右边找与它配对的元音。
                    right--;
                } else {
                    // 两端都是元音。用 temp 保存左边的原字符，避免被右边的字符覆盖后丢失。
                    char temp = chars[left];
                    chars[left] = chars[right];
                    chars[right] = temp;
                    left++;
                    right--;
                }
            }
            return new String(chars);
        }

        private boolean isVowel(char c) {
            // indexOf 找不到字符时返回 -1。'a' 的下标是 0，所以判断条件要包含 0。
            // 每次最多检查固定的 10 个字符，耗时为 O(1)。
            return "aeiouAEIOU".indexOf(c) >= 0;
        }
    }
    // leetcode submit region end(Prohibit modification and deletion)
}
