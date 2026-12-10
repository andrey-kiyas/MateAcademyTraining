package MateAcademy.leetcode.LC02Medium;

import java.util.Arrays;

/**
 * https://leetcode.com/problems/replace-elements-in-an-array/description
 */

public class LC2295ReplaceElementsInAnArray {
    public static void main(String[] args) {
        System.out.println(Arrays.toString(arrayChange(
                new int[]{1, 2, 4, 6},
                new int[][]{{1, 3}, {4, 7}, {6, 1}}
        ))); // [3, 2, 7, 1]

        System.out.println(Arrays.toString(arrayChange(
                new int[]{1, 2},
                new int[][]{{1, 3}, {2, 1}, {3, 2}}
        ))); // [2, 1]
    }

    public static int[] arrayChange(int[] nums, int[][] operations) {
        int[] indexMap = new int[1_000_001];

        for (int i = 0; i < nums.length; i++) {
            indexMap[nums[i]] = i;
        }

        for (int[] op : operations) {
            int oldVal = op[0];
            int newVal = op[1];

            int idx = indexMap[oldVal];
            nums[idx] = newVal;
            indexMap[newVal] = idx;
        }

        return nums;
    }
}
