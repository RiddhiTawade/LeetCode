
import java.util.*;

class Solution {

    class Group {
        int start;
        int length;

        Group(int start, int length) {
            this.start = start;
            this.length = length;
        }
    }

    class SparseTable {

        int[][] st;
        int[] log;
        int n;

        SparseTable(int[] arr) {

            n = arr.length;

            log = new int[n + 1];

            for (int i = 2; i <= n; i++) {
                log[i] = log[i / 2] + 1;
            }

            st = new int[log[n] + 1][n];

            for (int i = 0; i < n; i++) {
                st[0][i] = arr[i];
            }

            for (int j = 1; j < st.length; j++) {

                for (int i = 0;
                     i + (1 << j) <= n; i++) {

                    st[j][i] = Math.max(
                        st[j - 1][i],
                        st[j - 1][i + (1 << (j - 1))]
                    );
                }
            }
        }

        int query(int l, int r) {

            if (l > r) {
                return 0;
            }

            int j = log[r - l + 1];

            return Math.max(
                st[j][l],
                st[j][r - (1 << j) + 1]
            );
        }
    }

    public List<Integer> maxActiveSectionsAfterTrade(
        String s, int[][] queries) {

        int n = s.length();

        int ones = 0;

        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == '1') {
                ones++;
            }
        }

        List<Group> zeroGroups = new ArrayList<>();

        int[] zeroGroupIndex = new int[n];

        for (int i = 0; i < n; i++) {

            if (s.charAt(i) == '0') {

                if (i > 0 && s.charAt(i - 1) == '0') {

                    zeroGroups.get(zeroGroups.size() - 1).length++;

                } else {

                    zeroGroups.add(new Group(i, 1));
                }
            }

            zeroGroupIndex[i] = zeroGroups.size() - 1;
        }

        List<Integer> answer = new ArrayList<>();

        if (zeroGroups.isEmpty()) {

            for (int[] q : queries) {
                answer.add(ones);
            }

            return answer;
        }

        // Calculate sums of adjacent zero groups.
        int[] merge = new int[zeroGroups.size() - 1];

        for (int i = 0; i < merge.length; i++) {

            merge[i] = zeroGroups.get(i).length
                     + zeroGroups.get(i + 1).length;
        }

        SparseTable st = null;

        if (merge.length > 0) {
            st = new SparseTable(merge);
        }

        for (int[] q : queries) {

            int l = q[0];
            int r = q[1];

            int left = zeroGroupIndex[l] == -1
                ? -1
                : zeroGroups.get(zeroGroupIndex[l]).length
                  - (l - zeroGroups.get(zeroGroupIndex[l]).start);

            int right = zeroGroupIndex[r] == -1
                ? -1
                : r - zeroGroups.get(zeroGroupIndex[r]).start + 1;

            int start = zeroGroupIndex[l] + 1;

            int end = (s.charAt(r) == '1')
                ? zeroGroupIndex[r]
                : zeroGroupIndex[r] - 1;

            int startAdjacent = start;
            int endAdjacent = end - 1;

            int result = ones;

            // Case 1: Both boundaries belong to zero groups,
            // and there are no complete zero groups between them.
            if (s.charAt(l) == '0' &&
                s.charAt(r) == '0' &&
                zeroGroupIndex[l] + 1 == zeroGroupIndex[r]) {

                result = Math.max(
                    result,
                    ones + left + right
                );

            } else if (startAdjacent <= endAdjacent) {

                // Case 2: Fully covered adjacent zero groups.
                result = Math.max(
                    result,
                    ones + st.query(startAdjacent, endAdjacent)
                );
            }

            // Case 3: Partial left zero group + next full group.
            if (s.charAt(l) == '0' &&
                zeroGroupIndex[l] + 1 <=
                (s.charAt(r) == '1'
                    ? zeroGroupIndex[r]
                    : zeroGroupIndex[r] - 1)) {

                result = Math.max(
                    result,
                    ones + left +
                    zeroGroups.get(zeroGroupIndex[l] + 1).length
                );
            }

            // Case 4: Partial right zero group + previous full group.
            if (s.charAt(r) == '0' &&
                zeroGroupIndex[l] < zeroGroupIndex[r] - 1) {

                result = Math.max(
                    result,
                    ones + right +
                    zeroGroups.get(zeroGroupIndex[r] - 1).length
                );
            }

            answer.add(result);
        }

        return answer;
    }
}
