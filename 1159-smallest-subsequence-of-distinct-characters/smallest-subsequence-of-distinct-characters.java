
class Solution {
    public String smallestSubsequence(String s) {

        int[] frequency = new int[26];
        boolean[] visited = new boolean[26];

        // Count frequency of each character
        for (int index = 0; index < s.length(); index++) {
            frequency[s.charAt(index) - 'a']++;
        }

        StringBuilder stack = new StringBuilder();

        for (int index = 0; index < s.length(); index++) {

            char current = s.charAt(index);
            int position = current - 'a';

            frequency[position]--;

            // Skip if character is already present
            if (visited[position]) {
                continue;
            }

            // Remove larger characters if they appear again later
            while (stack.length() > 0 &&
                   current < stack.charAt(stack.length() - 1) &&
                   frequency[stack.charAt(stack.length() - 1) - 'a'] > 0) {

                char removed = stack.charAt(stack.length() - 1);

                stack.deleteCharAt(stack.length() - 1);

                visited[removed - 'a'] = false;
            }

            stack.append(current);
            visited[position] = true;
        }

        return stack.toString();
    }
}

