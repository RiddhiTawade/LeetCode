
class Solution {
    public void nextPermutation(int[] nums) {

        int n = nums.length;
        int index = -1;

        // Step 1: Find the first decreasing element from right
        for (int position = n - 2; position >= 0; position--) {
            if (nums[position] < nums[position + 1]) {
                index = position;
                break;
            }
        }

        // Step 2: Find the smallest greater element from right
        if (index != -1) {
            for (int position = n - 1; position > index; position--) {
                if (nums[position] > nums[index]) {

                    // Swap both elements
                    int temp = nums[position];
                    nums[position] = nums[index];
                    nums[index] = temp;

                    break;
                }
            }
        }

        // Step 3: Reverse the elements after index
        int start = index + 1;
        int end = n - 1;

        while (start < end) {

            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;

            start++;
            end--;
        }
    }
}
