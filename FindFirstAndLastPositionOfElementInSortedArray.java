public class FindFirstAndLastPositionOfElementInSortedArray {

    public int lowerBound(int arr[], int t, int n){
        if (arr == null || n < 0 || n > arr.length) {
            throw new IllegalArgumentException("n must be between 0 and arr.length");
        }
        int s = 0;
        int e = n-1;
        int m = 0;
        int ans = -1;
        while(s<=e){
            m = s+(e-s)/2;
            if(t == arr[m]){
                ans = m;
                e = m-1;
            }
            else if(t<arr[m]){
                e = m-1;
            }
            else{
                s = m+1;
            }
        }
        return ans;
    }
    
    public int upperBound(int arr[], int t, int n){
        if (arr == null || n < 0 || n > arr.length) {
            throw new IllegalArgumentException("n must be between 0 and arr.length");
        }
        int s = 0;
        int e = n-1;
        int m = 0;
        int ans = -1;
        while(s<=e){
            m = s+(e-s)/2;
            if(t == arr[m]){
                ans = m;
                s=m+1;
            }
            else if(t<arr[m]){
                e = m-1;
            }
            else{
                s = m+1;
            }
        }
        return ans;
    }
    public int[] searchRange(int[] nums, int t) {
        if (nums == null) {
            throw new IllegalArgumentException("nums must not be null");
        }

        int n = nums.length;
        int ans[] = new int[2];
        ans[0] = lowerBound(nums, t, n);
        ans[1] = upperBound(nums, t, n);
        return ans;
    }
}