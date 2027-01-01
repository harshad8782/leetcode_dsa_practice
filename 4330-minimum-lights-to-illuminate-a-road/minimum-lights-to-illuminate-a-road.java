import java.util.Arrays;

class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        // -1 means no working bulb starts at that index.
        int[] reach = new int[n];
        Arrays.fill(reach, -1);

        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                int left = Math.max(0, i - v);
                int right = Math.min(n - 1, i + v);
                if (right > reach[left]) {
                    reach[left] = right;
                }
            }
        }

        int added = 0;
        int covered = 0;
        int idx = 0;
        int existingEnd = -1;

        while (covered < n) {
            while (idx <= covered && idx < n) {
                if (reach[idx] > existingEnd) {
                    existingEnd = reach[idx];
                }
                idx++;
            }

            if (existingEnd >= covered) {
                covered = existingEnd + 1;
            } else {
                int pos = Math.min(n - 1, covered + 1);
                int newEnd = Math.min(n - 1, pos + 1);
                added++;
                covered = newEnd + 1;
            }
        }

        return added;
    }
}