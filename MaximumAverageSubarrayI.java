public class MaximumAverageSubarrayI {
    public double findMaxAverage(int[] nums, int k) {
        if (nums == null || k <= 0 || k > nums.length) {
            throw new IllegalArgumentException("k must be between 1 and nums.length");
        }

        int i=0;
        int j=0;
        long sum=0;
        int n=nums.length;
        long max = Long.MIN_VALUE;
        while(j<n){
            sum+=nums[j];
            if(j-i+1<k) j++;
            else if(j-i+1==k){
                max=Math.max(max,sum);
                sum-=nums[i];
                i++;j++;
            }
        }
        return (double) max/k;
    }
}
