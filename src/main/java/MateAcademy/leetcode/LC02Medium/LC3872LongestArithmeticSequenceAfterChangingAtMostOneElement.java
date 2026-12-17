package MateAcademy.leetcode.LC02Medium;

/**
 * https://leetcode.com/problems/longest-arithmetic-sequence-after-changing-at-most-one-element
 */

public class LC3872LongestArithmeticSequenceAfterChangingAtMostOneElement {
    public static void main(String[] args) {
        System.out.println(longestArithmetic(new int[]{9, 7, 5, 10, 1})); // 5
        System.out.println(longestArithmetic(new int[]{1, 2, 6, 7}));     // 3
    }

    public static int longestArithmetic(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];
        left[0] = 1;
        left[1] = 2;

        int maxLen = 2;
        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }
            maxLen = Math.max(maxLen, left[i]);
        }

        int[] right = new int[n];
        right[n - 1] = 1;
        right[n - 2] = 2;
        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
        }

        for (int i = 0; i < n; i++) {
            if (i > 0) {
                maxLen = Math.max(maxLen, left[i - 1] + 1);
            }
            if (i < n - 1) {
                maxLen = Math.max(maxLen, right[i + 1] + 1);
            }
            if (i > 0 && i < n - 1) {
                int diff = nums[i + 1] - nums[i - 1];
                if (diff % 2 == 0) {
                    int d = diff / 2;
                    int leftCount = (i >= 2 && nums[i - 1] - nums[i - 2] == d) ? left[i - 1] : 1;
                    int rightCount = (i <= n - 3 && nums[i + 2] - nums[i + 1] == d) ? right[i + 1] : 1;
                    maxLen = Math.max(maxLen, leftCount + 1 + rightCount);
                }
            }
        }

        return maxLen;
    }
}
