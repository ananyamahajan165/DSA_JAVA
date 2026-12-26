import java.util.HashMap;

public class TwoSum {
    public int[] twoSum(int[] nums, int target) {
        if (nums == null) {
            throw new IllegalArgumentException("nums must not be null");
        }

        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            long complement = (long) target - nums[i];
            if (complement >= Integer.MIN_VALUE && complement <= Integer.MAX_VALUE
                    && map.containsKey((int) complement)) {
                return new int[]{map.get((int) complement), i};
            } else {
                map.put(nums[i],i);
            }
        }  
        return new int[]{};
    }
}
