
import java.util.*;

class Brute {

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
        int m = a.length;
        int n = b.length;

        int i = 0, j = 0, k = 0;
        int x = (m + n) / 2;
        int y = x - 1;
        int p = 0, q = 0;

        while (i < m && j < n) {
            if (a[i] < b[j]) {
                if (k == x) {
                    p = a[i];
                }
                if (k == y) {
                    q = a[i];
                }
                i++;
            } else {
                if (k == x) {
                    p = b[j];
                }
                if (k == y) {
                    q = b[j];
                }
                j++;
            }
            k++;
        }

        while (i < m) {
            if (k == x) {
                p = a[i];
            }
            if (k == y) {
                q = a[i];
            }
            i++;
            k++;
        }
        while (j < n) {
            if (k == x) {
                p = b[j];
            }
            if (k == y) {
                q = b[j];
            }
            j++;
            k++;
        }

        if ((m + n) % 2 == 0) {
            return (p + q) / 2.0;
        } else {
            return p;
        }
    }
}
