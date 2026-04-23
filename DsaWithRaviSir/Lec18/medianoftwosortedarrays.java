public class medianoftwosortedarrays {
    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 5, 6};
        int[] b = {7, 8, 9, 10, 11};

        double median = findMedianSortedArrays(a, b);
        System.out.println("Median = " + median);
    }


    static double findMedianSortedArrays(int[] a, int[] b) {
        if (a == null || b == null) {
            throw new IllegalArgumentException("Input arrays must not be null.");
        }

        if (a.length > b.length) {
            return findMedianSortedArrays(b, a);
        }

        int n = a.length;
        int m = b.length;
        if (n == 0 && m == 0) {
            throw new IllegalArgumentException("At least one array must be non-empty.");
        }

        int low = 0;
        int high = n;
        int totalLeft = (n + m + 1) / 2;

        while (low <= high) {
            int i = (low + high) >>> 1;
            int j = totalLeft - i;

            int aLeft = (i == 0) ? Integer.MIN_VALUE : a[i - 1];
            int aRight = (i == n) ? Integer.MAX_VALUE : a[i];
            int bLeft = (j == 0) ? Integer.MIN_VALUE : b[j - 1];
            int bRight = (j == m) ? Integer.MAX_VALUE : b[j];

            if (aLeft <= bRight && bLeft <= aRight) {
                if (((n + m) & 1) == 0) {
                    int leftMax = Math.max(aLeft, bLeft);
                    int rightMin = Math.min(aRight, bRight);
                    return (leftMax + rightMin) / 2.0;
                }
                return Math.max(aLeft, bLeft);
            }

            if (aLeft > bRight) {
                high = i - 1;
            } else {
                low = i + 1;
            }
        }

        throw new IllegalStateException("Inputs are not sorted.");
    }
}
