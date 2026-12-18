
class Solution {
    public int minAbsoluteSumDiff(int[] nums1, int[] nums2) {
        int size = nums1.length;
        int[] sorted = nums1.clone();
        Arrays.sort(sorted);

        int MOD = 1_000_000_007;

        long sum = 0;
        long red = 0;

        for (int i = 0; i < size; i++) {
            int diff = Math.abs(nums1[i] - nums2[i]);
            sum = (sum + diff) % MOD;

            int newIndex = findClosest(sorted, nums2[i]);

            long newDiff = Math.abs(sorted[newIndex] - nums2[i]);

            red = Math.max(red, diff - newDiff);
        }

        return (int) ((sum - red + MOD) % MOD);
    }

    private static int findClosest(int[] sorted, int n) {
        int low = 0;
        int high = sorted.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (sorted[mid] == n) return mid;
            else if (sorted[mid] < n) low = mid + 1;
            else high = mid - 1;
        }

        if (low >= sorted.length) return high;
        if (high < 0) return low;

        return Math.abs((long) sorted[low] - n) < Math.abs((long) sorted[high] - n) ? low : high;
    }
}
