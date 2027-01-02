import java.util.*;

public class CheckPrime {
    static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        for (int i = 2; i <= n / i; i++) {
            if (n % i == 0) {
                return false;
            }  
        }
        return true;
    }
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();
            for (long i = 2; i <= n; i++) {
                if (isPrime((int) i)) {
                    System.out.print(i + " ");
                }
            }
        }
    }
}
