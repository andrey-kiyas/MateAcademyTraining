package MateAcademy.leetcode.LC02Medium;

/**
 * https://leetcode.com/problems/
 */

public class LC1201UglyNumberIII {
    public static void main(String[] args) {
        LC1201UglyNumberIII solver = new LC1201UglyNumberIII();
        System.out.println(solver.nthUglyNumber(3, 2, 3, 5));   // 4
        System.out.println(solver.nthUglyNumber(4, 2, 3, 4));   // 6
        System.out.println(solver.nthUglyNumber(5, 2, 11, 13)); // 10
    }

    public int nthUglyNumber(int n, int a, int b, int c) {
        long ab = lcm(a, b);
        long ac = lcm(a, c);
        long bc = lcm(b, c);
        long abc = lcm(ab, c);

        long left = 1;
        long right = 2_000_000_000L;

        while (left < right) {
            long mid = left + (right - left) / 2;
            long count = mid / a + mid / b + mid / c
                    - mid / ab - mid / ac - mid / bc
                    + mid / abc;

            if (count < n) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        return (int) left;
    }

    private long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    private long lcm(long a, long b) {
        return (a / gcd(a, b)) * b;
    }
}
