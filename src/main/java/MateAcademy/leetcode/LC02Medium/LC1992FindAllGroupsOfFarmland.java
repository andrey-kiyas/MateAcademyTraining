package MateAcademy.leetcode.LC02Medium;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * https://leetcode.com/problems/find-all-groups-of-farmland
 */

public class LC1992FindAllGroupsOfFarmland {
    public static void main(String[] args) {
        System.out.println(Arrays.deepToString(findFarmland(new int[][]{
                {1, 0, 0},
                {0, 1, 1},
                {0, 1, 1}
        }))); // [[0, 0, 0, 0], [1, 1, 2, 2]]

        System.out.println(Arrays.deepToString(findFarmland(new int[][]{
                {1, 1},
                {1, 1}
        }))); // [[0, 0, 1, 1]]

        System.out.println(Arrays.deepToString(findFarmland(new int[][]{
                {0}
        }))); // []
    }

    public static int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;
        List<int[]> groups = new ArrayList<>();

        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (land[r][c] == 1
                        && (r == 0 || land[r - 1][c] == 0)
                        && (c == 0 || land[r][c - 1] == 0)) {

                    int r2 = r;
                    int c2 = c;

                    while (r2 + 1 < m && land[r2 + 1][c] == 1) {
                        r2++;
                    }

                    while (c2 + 1 < n && land[r][c2 + 1] == 1) {
                        c2++;
                    }

                    groups.add(new int[]{r, c, r2, c2});
                }
            }
        }

        return groups.toArray(new int[groups.size()][]);
    }
}
