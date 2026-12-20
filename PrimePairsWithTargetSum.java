import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public class PrimePairsWithTargetSum {
    int N = 1000000;
    int[] prime = new int[N];
    public void sieve(){
        Arrays.fill(prime,1);
        prime[0] = 0;
        prime[1] = 0;
        for(int i=2;i*i<N;i++){
            if(prime[i]==1){
                for(int j=i*i;j<N;j+=i){
                    prime[j]=0;
                }
            }
        }
    }
    public List<List<Integer>> findPrimePairs(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n must not be negative");
        }
        if (n < 4) {
            return new ArrayList<>();
        }
        if (n >= N) {
            throw new IllegalArgumentException("n must be less than " + N);
        }

        sieve();
        int l=2;
        int r=n-1;
        List<List<Integer>> ans = new ArrayList<>();
        while(l<=r){
            if(prime[l]==0){
                l++;
                continue;
            }
            else if(prime[r]==0){
                r--;
                continue;
            }
            else if(l+r==n){
                List<Integer> temp = new ArrayList<>();
                temp.add(l);
                temp.add(r);
                ans.add(temp);
                l++;
                r--;
            }
            else if(l+r<n){
                l++;
            }
            else{
                r--;
            }
        }
        return ans;
    }
}
