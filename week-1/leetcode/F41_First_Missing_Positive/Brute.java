
import java.util.*;

class Brute {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }
        System.out.println(firstMissingPositive(nums));
    }

    public static int firstMissingPositive(int[] nums) {
        Arrays.sort(nums);
        int res = 1;
        for(int x : nums) {
            if(x < res) continue;
            if(x > res) return res;
            res++; 
        }
        return res;
    }
}
