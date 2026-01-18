
import java.util.*;

class Brute {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String haystack = sc.next();
        String needle = sc.next();
        System.out.println(strStr(haystack, needle));
    }

    public static int strStr(String haystack, String needle) {
        int h = haystack.length();
        int n = needle.length();

        for(int i = 0; i <= h - n; i++) {
            int c = 0;
            for(int j = 0; j < n; j++) {
                if(haystack.charAt(i + j) == needle.charAt(j)) c++;
                else break;
            }
            if(c == n) return i;
        }

        return -1;
    }
}
