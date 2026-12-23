class Solution {
    public String smallestPalindrome(String s) {

        int[] freq = new int[26];

        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        StringBuilder first = new StringBuilder();
        StringBuilder middle = new StringBuilder();

        for (int i = 0; i < 26; i++) {

            if (freq[i] % 2 != 0) {
                middle.append((char) ('a' + i));
            }

            for (int j = 0; j < freq[i] / 2; j++) {
                first.append((char) ('a' + i));
            }
        }

        StringBuilder second = new StringBuilder(first);
        second.reverse();

        return first.toString() + middle.toString() + second.toString();
    }
}