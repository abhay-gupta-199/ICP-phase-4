
import java.util.*;

class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        String t = sc.next();
        System.out.println(backspaceCompare(s, t));
    }

    public static boolean backspaceCompare(String s, String t) {
        Stack<Character> ss = new Stack<>();

        for (char ch : s.toCharArray()) {
            if (ch == '#') {
                if (ss.isEmpty()) {
                    continue;
                }
                ss.pop();
            } else {
                ss.push(ch);
            }
        }

        Stack<Character> st = new Stack<>();
        for (char ch : t.toCharArray()) {
            if (ch == '#') {
                if (st.isEmpty()) {
                    continue;
                }
                st.pop();
            } else {
                st.push(ch);
            }
        }

        while (!ss.isEmpty() && !st.isEmpty()) {
            if (!Objects.equals(ss.pop(), st.pop())) {
                return false;
            }
        }

        return ss.isEmpty() && st.isEmpty();
    }
}
