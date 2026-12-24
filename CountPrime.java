import java.util.Scanner;

public class CountPrime {
    static boolean isPrime(int n){
        if(n<=1) return false;
        for(int i=2;i<=n/i;i++){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }
    static int range(int a,int b){
        int count = 0;
        for(long i=a;i<=b;i++){
            if(isPrime((int)i)){
                System.out.print(i+" ");
                count++;
            }
        }
        return count;
    }
    public static void main(String args[]) {
        try (Scanner sc = new Scanner(System.in)) {
            int L = sc.nextInt();
            int R = sc.nextInt();
            range(L, R);
        }
    }
}
