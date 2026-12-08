
class Solution {
    public int minimumAverageDifference(int[] nums) {

        long totalSum = 0;

        for (int num : nums) {
            totalSum += num;
        }

        long leftSum = 0;
        long minDifference = Long.MAX_VALUE;
        int result = 0;

        for (int i = 0; i < nums.length; i++) {

            leftSum += nums[i];

            long leftAverage = leftSum / (i + 1);

            long rightAverage = 0;

            if (i != nums.length - 1) {
                rightAverage = (totalSum - leftSum) / (nums.length - i - 1);
            }

            long difference = Math.abs(leftAverage - rightAverage);

            if (difference < minDifference) {
                minDifference = difference;
                result = i;
            }
        }

        return result;
    }
}
