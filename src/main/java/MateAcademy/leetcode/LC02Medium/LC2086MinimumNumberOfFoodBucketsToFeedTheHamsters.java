package MateAcademy.leetcode.LC02Medium;

/**
 * https://leetcode.com/problems/minimum-number-of-food-buckets-to-feed-the-hamsters
 */

public class LC2086MinimumNumberOfFoodBucketsToFeedTheHamsters {
    public static void main(String[] args) {
        System.out.println(minimumBuckets("H..H"));  // 2
        System.out.println(minimumBuckets(".H.H.")); // 1
        System.out.println(minimumBuckets(".HHH.")); // -1
    }

    public static int minimumBuckets(String hamsters) {
        char[] arr = hamsters.toCharArray();
        int n = arr.length;
        int buckets = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] == 'H') {
                if (i > 0 && arr[i - 1] == 'B') {
                    continue;
                }

                if (i + 1 < n && arr[i + 1] == '.') {
                    arr[i + 1] = 'B';
                    buckets++;
                }
                else if (i > 0 && arr[i - 1] == '.') {
                    arr[i - 1] = 'B';
                    buckets++;
                }
                else {
                    return -1;
                }
            }
        }

        return buckets;
    }
}
