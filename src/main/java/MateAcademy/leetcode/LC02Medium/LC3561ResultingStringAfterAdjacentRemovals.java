package MateAcademy.leetcode.LC02Medium;

/**
 * https://leetcode.com/problems/resulting-string-after-adjacent-removals
 */

public class LC3561ResultingStringAfterAdjacentRemovals {
    public static void main(String[] args) {
        System.out.println(resultingString("abc"));  // c
        System.out.println(resultingString("adcb")); // ""
        System.out.println(resultingString("zadb")); // db
    }

    public static String resultingString(String s) {
        StringBuilder stack = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char curr = s.charAt(i);
            int len = stack.length();

            if (len > 0 && areConsecutive(stack.charAt(len - 1), curr)) {
                stack.deleteCharAt(len - 1);
            } else {
                stack.append(curr);
            }
        }

        return stack.toString();
    }

    private static boolean areConsecutive(char a, char b) {
        int diff = Math.abs(a - b);
        return diff == 1 || diff == 25;
    }
}
