import java.util.Scanner;

public class bruteforcePrime {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();
            int count = 0;
            if (n < 2) {
                System.out.print("false");
            } else {
                for (int i = 2; i < n; i++) {
                    if (n % i == 0) {
                        count++;
                    }
                }
                if (count == 0) {
                    System.out.print("true");
                } else {
                    System.out.print("false");
                }
            }
        }
    }
}