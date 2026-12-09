package MateAcademy.leetcode.LC03Hard;

/**
 * https://leetcode.com/problems/match-substring-after-replacement
 */

public class LC2301MatchSubstringAfterReplacement {
    public static void main(String[] args) {
        System.out.println(matchReplacement(
                "fool3e7bar",
                "leet",
                new char[][]{{'e', '3'}, {'t', '7'}, {'t', '8'}}
        )); // true

        System.out.println(matchReplacement(
                "fooleetbar",
                "f00l",
                new char[][]{{'o', '0'}}
        )); // false

        System.out.println(matchReplacement(
                "Fool33tbaR",
                "leetd",
                new char[][]{{'e', '3'}, {'t', '7'}, {'t', '8'}, {'d', 'b'}, {'p', 'b'}}
        )); // true
    }

    public static boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();
        int m = sub.length();

        boolean[][] canReplace = new boolean[128][128];
        for (int i = 0; i < 128; i++) {
            canReplace[i][i] = true;
        }
        for (char[] map : mappings) {
            canReplace[map[0]][map[1]] = true;
        }

        char[] sChars = s.toCharArray();
        char[] subChars = sub.toCharArray();

        for (int i = 0; i <= n - m; i++) {
            boolean match = true;
            for (int j = 0; j < m; j++) {
                if (!canReplace[subChars[j]][sChars[i + j]]) {
                    match = false;
                    break;
                }
            }
            if (match) {
                return true;
            }
        }

        return false;
    }
}
