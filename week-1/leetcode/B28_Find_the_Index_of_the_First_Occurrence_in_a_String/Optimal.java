
import java.util.*;

class Optimal {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String haystack = sc.next();
        String needle = sc.next();
        System.out.println(strStr(haystack, needle));
    }

    // public static int strStr(String haystack, String needle) {
    //     return haystack.indexOf(needle);
    // }

    public static int strStr(String haystack, String needle) {
        int h = haystack.length();
        int n = needle.length();

        for (int i = 0; i <= h - n; i++) {
            if(haystack.substring(i, i + n).equals(needle)) {
                return i;
            }
        }

        return -1;
    }
}
