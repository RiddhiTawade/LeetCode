
import java.util.*;

class Solution {
    public int flipLights(int n, int presses) {

        n = Math.min(n, 6);

        Set<Integer> current = new HashSet<>();
        current.add((1 << n) - 1);

        for (int p = 0; p < presses; p++) {
            Set<Integer> next = new HashSet<>();

            for (int state : current) {

                // Button 1: Flip all bulbs
                next.add(state ^ ((1 << n) - 1));

                // Button 2: Flip even-positioned bulbs
                int even = 0;
                for (int i = 1; i < n; i += 2) {
                    even |= (1 << i);
                }
                next.add(state ^ even);

                // Button 3: Flip odd-positioned bulbs
                int odd = 0;
                for (int i = 0; i < n; i += 2) {
                    odd |= (1 << i);
                }
                next.add(state ^ odd);

                // Button 4: Flip bulbs at positions 1, 4, 7...
                int third = 0;
                for (int i = 0; i < n; i += 3) {
                    third |= (1 << i);
                }
                next.add(state ^ third);
            }

            current = next;
        }

        return current.size();
    }
}
