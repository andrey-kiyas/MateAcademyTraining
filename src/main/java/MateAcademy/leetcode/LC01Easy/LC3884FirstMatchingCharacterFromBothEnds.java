package MateAcademy.leetcode.LC01Easy;

public class LC3884FirstMatchingCharacterFromBothEnds {
    public static void main(String[] args) {
        LC3884FirstMatchingCharacterFromBothEnds solver = new LC3884FirstMatchingCharacterFromBothEnds();

        System.out.println(solver.firstMatchingIndex("abcacbd")); // 1
        System.out.println(solver.firstMatchingIndex("abc"));     // 1
        System.out.println(solver.firstMatchingIndex("abcdab"));  // -1
    }

    public int firstMatchingIndex(String s) {
        int n = s.length();

        for (int i = 0; i <= n / 2; i++) {
            if (s.charAt(i) == s.charAt(n - i - 1)) {
                return i;
            }
        }

        return -1;
    }
}
