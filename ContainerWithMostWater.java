public class ContainerWithMostWater {
    public int maxArea(int[] height) {
        if (height == null) {
            throw new IllegalArgumentException("height must not be null");
        }
        for (int value : height) {
            if (value < 0) {
                throw new IllegalArgumentException("height values must not be negative");
            }
        }

        int left = 0;
        int right = height.length - 1;
        int maxArea = 0;
        while (left < right) {
            int width = right - left;
            int currArea = width * Math.min(height[left], height[right]);
            maxArea = Math.max(maxArea, currArea);
            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }
        return maxArea;
    }
}
