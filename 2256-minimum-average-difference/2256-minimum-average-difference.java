
class Solution {
    public int minimumAverageDifference(int[] nums) {
        long total = 0;
        for (int num : nums) {
            total += num;
        }

        long left = 0;
        long minDiff = Long.MAX_VALUE;
        int result = 0;
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            left += nums[i];
            long right = total - left;
            long leftAvg = left / (i + 1);
            long rightAvg = 0;
            if (i != n - 1) {
                rightAvg = right / (n - i - 1);
            }
            long diff = Math.abs(leftAvg - rightAvg);
            if (diff < minDiff) {
                minDiff = diff;
                result = i;
            }
        }
        return result;
    }
}
