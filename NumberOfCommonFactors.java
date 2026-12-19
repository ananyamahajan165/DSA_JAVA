public class NumberOfCommonFactors {
    int gcd(int a,int b){
        if(b==0) return a;
        return gcd(b,a%b);
    }
    public int commonFactors(int a, int b) {
        if (a <= 0 || b <= 0) {
            throw new IllegalArgumentException("Both inputs must be positive");
        }

        int count = 0;
        int g = gcd(a,b);
        for (int i = 1; i <= g / i; i++) {
            if (g % i == 0) {
                count += (i == g / i) ? 1 : 2;
            }
        }
        
        return count;
    }
}
