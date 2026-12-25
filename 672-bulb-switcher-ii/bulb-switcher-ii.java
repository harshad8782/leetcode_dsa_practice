class Solution {
    public int flipLights(int n, int presses) {
        // No button pressed -> only the initial state (all on).
        if (presses == 0) {
            return 1;
        }

        // Only 1 bulb -> either on or off.
        if (n == 1) {
            return 2;
        }

        // 2 bulbs -> 3 states with 1 press, all 4 states with 2+ presses.
        if (n == 2) {
            return presses == 1 ? 3 : 4;
        }

        // 3 or more bulbs -> pattern repeats every 6 bulbs, max 8 unique states.
        if (presses == 1) {
            return 4;
        }
        if (presses == 2) {
            return 7;
        }
        return 8;
    }
}