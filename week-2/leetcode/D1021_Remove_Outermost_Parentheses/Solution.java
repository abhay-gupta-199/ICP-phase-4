
import java.util.*;

class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        System.out.print(removeOuterParentheses(s));
    }

    public static String removeOuterParentheses(String s) {
        int c = 0;
        StringBuilder res = new StringBuilder();
        for (char ch : s.toCharArray()) {
            if (ch == '(') {
                if (c > 0) {
                    res.append('(');
                }
                c++;
            } else {
                c--;
                if (c > 0) {
                    res.append(')');
                }
            }
        }
        return res.toString();
    }
}
