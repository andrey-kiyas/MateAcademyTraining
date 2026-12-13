package MateAcademy.leetcode.LC01Easy;

/**
 * https://leetcode.com/problems/replace-all-digits-with-characters
 */

public class LC1844ReplaceAllDigitsWithCharacters {
    public static void main(String[] args) {
        System.out.println(replaceDigits("a1c1e1"));    // abcdef
        System.out.println(replaceDigits("a1b2c3d4e")); // abbdcfdhe
    }

    public static String replaceDigits(String s) {
        char[] chars = s.toCharArray();

        for (int i = 1; i < chars.length; i += 2) {
            chars[i] = (char) (chars[i - 1] + (chars[i] - '0'));
        }

        return new String(chars);
    }
}
