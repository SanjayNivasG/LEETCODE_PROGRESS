
class Solution {
    public int minimumAverageDifference(int[] nums) {
        long total = 0;
        for (int num : nums) {
            total += num;
        }

        long leftSum = 0;
        long minDiff = Long.MAX_VALUE;
        int result = 0;

        for (int i = 0; i < nums.length; i++) {
            leftSum += nums[i];
            long rightSum = total - leftSum;

            long leftAvg = leftSum / (i + 1);
            long rightAvg = 0;

            if (i != nums.length - 1) {
                rightAvg = rightSum / (nums.length - i - 1);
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
