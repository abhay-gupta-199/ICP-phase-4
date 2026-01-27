
import java.util.*;

class Optimal {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        System.out.println(checkValidString(s));
    }

    public static boolean checkValidString(String s) {
        int min = 0, max = 0;

        for (char ch : s.toCharArray()) {
            if (ch == '(') {
                min++;
                max++;
            } else if (ch == ')') {
                min--;
                max--;
                if (max < 0) {
                    return false;
                }
            } else {
                min--;
                max++;
            }
            if (min < 0) {
                min = 0;
            }
        }

        return min == 0;
    }
}
