
class Solution {
    public int uniqueXorTriplets(int[] nums) {

        int max = 0;

        for (int num : nums) {
            max = Math.max(max, num);
        }

        int size = 1;

        while (size <= max) {
            size *= 2;
        }

        boolean[] pairXor = new boolean[size];
        boolean[] tripletXor = new boolean[size];

        // Calculate all possible pair XOR values
        for (int i = 0; i < nums.length; i++) {
            for (int j = i; j < nums.length; j++) {

                int xor = nums[i] ^ nums[j];

                pairXor[xor] = true;
            }
        }

        // Calculate all possible triplet XOR values
        for (int i = 0; i < size; i++) {

            if (pairXor[i]) {

                for (int num : nums) {

                    int xor = i ^ num;

                    tripletXor[xor] = true;
                }
            }
        }

        // Count unique XOR values
        int count = 0;

        for (int i = 0; i < size; i++) {
            if (tripletXor[i]) {
                count++;
            }
        }

        return count;
    }
}
