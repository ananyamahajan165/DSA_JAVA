import java.util.*;
public class GcdLcm {
    static int gcd(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);
        if(b==0) return a;
        return gcd(b,a%b);
    }
    static int lcm(int a, int b) {
        if(a == 0 || b == 0) return 0;
        int reducedA = a / gcd(a, b);
        return Math.abs(reducedA * b);
    }
    public static void main(String args[]) {
        try (Scanner sc = new Scanner(System.in)) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            System.out.println("GCD = " + gcd(a, b));
            System.out.println("LCM = " + lcm(a, b));
        }
    }
}

