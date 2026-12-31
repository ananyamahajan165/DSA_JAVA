public class FindNthRoot {
    public int nthRoot(int n, int m) {

        if (n <= 0)
            return -1;

        if (m == 0)
            return 0;
        if (m < 0)
            return -1;

        int low = 1;
        int high = m;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            long power = 1;
            for (int i = 1; i <= n; i++) {
                if (power > m / mid) {
                    power = m + 1L;
                    break;
                }
                power *= mid;
            }

            if (power == m) {
                return mid;
            } else if (power < m) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return -1;
    }
}
