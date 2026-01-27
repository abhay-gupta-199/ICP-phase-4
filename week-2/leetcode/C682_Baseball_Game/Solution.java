
import java.util.*;

class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String[] op = new String[n];
        for (int i = 0; i < n; i++) {
            op[i] = sc.next();
        }
        System.out.println(calPoints(op));
    }

    public static int calPoints(String[] operations) {
        Stack<Integer> st = new Stack<>();
        for (String s : operations) {
            switch (s) {
                case "C" ->
                    st.pop();
                case "D" -> {
                    int score = 2 * st.peek();
                    st.push(score);
                }
                case "+" -> {
                    int top = st.pop();
                    int score = top + st.peek();
                    st.push(top);
                    st.push(score);
                }
                default ->
                    st.push(Integer.valueOf(s));
            }
        }

        int res = 0;
        while (!st.isEmpty()) {
            res += st.pop();
        }
        return res;
    }
}
