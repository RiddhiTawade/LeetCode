class Solution {
    public long appealSum(String s) {

        int[] last = new int[26];

        for (int i = 0; i < 26; i++) {
            last[i] = -1;
        }

        long result = 0;
        long current = 0;

        for (int i = 0; i < s.length(); i++) {

            int index = s.charAt(i) - 'a';

            current += i - last[index];

            result += current;

            last[index] = i;
        }

        return result;
    }
}