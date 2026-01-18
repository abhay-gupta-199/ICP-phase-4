
import java.util.*;

class Optimal {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int[] a = new int[m];
        for (int i = 0; i < m; i++) {
            a[i] = sc.nextInt();
        }
        int n = sc.nextInt();
        int[] b = new int[n];
        for (int i = 0; i < n; i++) {
            b[i] = sc.nextInt();
        }

        System.out.println(findMedianSortedArrays(a, b));
    }

    public static double findMedianSortedArrays(int[] a, int[] b) {
        int n1 = a.length;
        int n2 = b.length;
        if (n1 > n2) {
            return findMedianSortedArrays(b, a);
        }

        int total = n1 + n2;
        int half = (total + 1) / 2;
        int l = 0, r = a.length;

        while (l <= r) {
            int al = l + (r - l) / 2;
            int bl = half - al;

            int a_left = (al == 0) ? Integer.MIN_VALUE : a[al - 1];
            int a_right = (al == a.length) ? Integer.MAX_VALUE : a[al];
            int b_left = (bl == 0) ? Integer.MIN_VALUE : b[bl - 1];
            int b_right = (bl == b.length) ? Integer.MAX_VALUE : b[bl];

            if (a_left <= b_right && b_left <= a_right) {
                if (total % 2 == 0) {
                    return (Math.max(a_left, b_left) + Math.min(a_right, b_right)) / 2.0;
                } else {
                    return Math.max(a_left, b_left) / 1.0;
                }
            } else if (a_left > b_right) {
                r = al - 1;
            } else if (b_left > a_right) {
                l = al + 1;
            }
        }
        return 0;
    }
}
