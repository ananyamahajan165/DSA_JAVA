public class MedianOfTwoSortedArrays {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        if (nums1 == null || nums2 == null) {
            throw new IllegalArgumentException("Input arrays must not be null");
        }

        int m = nums1.length;
        int n = nums2.length;
        if (m + n == 0) {
            throw new IllegalArgumentException("At least one array must be non-empty");
        }

        int[] arr = new int[m + n];

        int i = 0, j = 0, k = 0;

        while (i < m && j < n) {
            if (nums1[i] < nums2[j]) {
                arr[k] = nums1[i];
                i++;
            } else {
                arr[k] = nums2[j];
                j++;
            }
            k++;
        }
        while (i < m) {
            arr[k++] = nums1[i++];
        }

        while (j < n) {
            arr[k++] = nums2[j++];
        }

        int len = arr.length;

        if (len % 2 == 1) {
            return arr[len / 2];
        } else {
            return ((long) arr[len / 2] + arr[len / 2 - 1]) / 2.0;
        }
    }
}
