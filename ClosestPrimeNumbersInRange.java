import java.util.Arrays;

public class ClosestPrimeNumbersInRange {
    int N = 1000001;
    int prime[] = new int[N];
    public void sieve(){
        Arrays.fill(prime,1);
        prime[0]=0;
        prime[1]=0;
        for(int i=2;i*i<N;i++){
            if(prime[i]==1){
                for(int j=i*i;j<N;j+=i){
                    prime[j]=0;
                }
            }
        }
    }
    public int[] closestPrimes(int left, int right) {
        if (left < 0 || right < left || right >= N) {
            throw new IllegalArgumentException("Range must be within 0 and " + (N - 1));
        }

        sieve();
        int ans[] = {-1,-1};
        int mindiff = Integer.MAX_VALUE;
        int prev = -1;
        for(int i=left;i<=right;i++){
            if(prime[i]==0){
                continue;
            }
            if(prev!=-1 && i-prev<mindiff){
                    mindiff=i-prev;
                    ans[0]=prev;
                    ans[1]=i;
            }
            prev=i;
        }
        return ans;
    }
}
