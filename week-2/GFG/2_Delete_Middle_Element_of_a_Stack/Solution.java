
import java.util.*;

class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<Integer> st = new Stack<>();
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            st.push(sc.nextInt());
        }
        deleteMid(st);
    }

    // Function to delete middle element of a stack.
    public static void deleteMid(Stack<Integer> s) {
        int mid = s.size() / 2;
        int c = 0;
        while (!s.isEmpty()) {
            System.out.print(s.pop() + " ");
            c++;
            if (c == mid) {
                s.pop();
            }
        }
    }
}
