
import java.util.*;

class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        System.out.println(reverse(s));
    }

    public static String reverse(String s) {
        Stack<Character> st = new Stack<>();
        for (char ch : s.toCharArray()) {
            st.push(ch);
        }

        StringBuilder res = new StringBuilder();
        while (!st.isEmpty()) {
            res.append(st.pop());
        }

        return res.toString();
    }
}
