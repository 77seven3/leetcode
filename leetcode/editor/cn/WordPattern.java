package leetcode.editor.cn;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * 判断 pattern 中的字母与 s 中的单词能否按顺序一一对应。
 * 相同字母必须对应相同的单词，不同字母必须对应不同的单词。
 */
public class WordPattern {
    public static void main(String[] args) {
        Solution solution = new WordPattern().new Solution();
        System.out.println(solution.wordPattern("abba", "dog cat cat dog"));  // true，a 对应 dog，b 对应 cat
        System.out.println(solution.wordPattern("abba", "dog cat cat fish")); // false，最后的 a 应该对应 dog
        System.out.println(solution.wordPattern("aaaa", "dog cat cat dog"));  // false，第二个 a 对应了 cat
        System.out.println(solution.wordPattern("ab", "dog dog"));            // false，a 和 b 不能共用 dog
        System.out.println(solution.wordPattern("ab", "dog"));                // false，少了一个单词
        System.out.println(solution.wordPattern("aa", "dog dog"));            // true，同一个字母可以重复匹配 dog
    }

    // leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        /**
         * 用 Map 记录每个字母对应的单词，用 Set 记录已经分配给字母的单词。
         * 设 m 为 pattern 的长度，n 为 s 的长度。拆分和匹配的平均时间复杂度为 O(m + n)，
         * 额外空间复杂度为 O(n)，主要用于保存拆分后的单词。
         */
        public boolean wordPattern(String pattern, String s) {
            // 题目保证单词之间只有一个空格，首尾也没有空格，可以直接按空格拆分。
            // 每个字母都要匹配一个完整的单词，所以要比较字母个数和单词个数。
            String[] words = s.split(" ");
            if (pattern.length() != words.length) {
                return false;
            }

            Map<Character, String> letterToWord = new HashMap<>();
            Set<String> usedWords = new HashSet<>();
            for (int i = 0; i < words.length; i++) {
                char letter = pattern.charAt(i);
                String word = words[i];
                String expectedWord = letterToWord.get(letter);

                if (expectedWord != null) {
                    // 这个字母出现过，必须沿用第一次的对应关系。用 equals 比较单词内容。
                    // 例如 a 已经对应 dog，后面再遇到 a 时就不能匹配 cat。
                    if (!expectedWord.equals(word)) {
                        return false;
                    }
                } else {
                    // 这个字母第一次出现。Set.add 在单词已存在时返回 false，说明其他字母已占用它。
                    // 例如 ab 匹配 dog dog 时，a 已经用了 dog，所以不能再把 dog 分给 b。
                    if (!usedWords.add(word)) {
                        return false;
                    }
                    letterToWord.put(letter, word);
                }
            }
            return true;
        }
    }
    // leetcode submit region end(Prohibit modification and deletion)
}
