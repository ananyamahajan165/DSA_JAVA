public class TwoSumIIInputArrayIsSorted {
    public int[] twoSum(int[] nums, int target) {
        if (nums == null) {
            throw new IllegalArgumentException("nums must not be null");
        }
        if (nums.length < 2) {
            return new int[]{-1, -1};
        }

        int l=0;
        int r=nums.length-1;
        while(l<r){
            long sum=(long) nums[l]+nums[r];
            if(sum==target){
                return new int[]{l+1,r+1};
            }
            else if(sum<target){
                l++;
            }
            else{
            r--;
            }
        }
        return new int[]{-1,-1};
    }
}