
import java.util.*;

class Optimal {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(countPrimes(n));
    }

    public static int countPrimes(int n) {
        boolean[] isPrime = new boolean[n];
        Arrays.fill(isPrime, true);
        isPrime[0] = isPrime[1] = false;
        for (int i = 2; i * i < n; i++) {
            if (isPrime[i]) {
                for (int mul = i * i; mul < n; mul += i) {
                    isPrime[mul] = false;
                }
            }
        }
        int c = 0;
        for (int i = 0; i < n; i++) {
            if (isPrime[i]) {
                c++;
            }
        }
        return c;
    }
}
