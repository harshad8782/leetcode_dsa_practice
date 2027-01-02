class Solution {
    public int secondHighest(String s) {

        int largest = -1;   // biggest digit found so far
        int second = -1;    // second biggest digit found so far

        // Look at every character one by one
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            // Skip letters, we only care about digits
            if (!Character.isDigit(c)) {
                continue;
            }

            // Convert character to number, e.g. '7' -> 7
            int digit = c - '0';

            if (digit > largest) {
                // New biggest: the old biggest becomes second
                second = largest;
                largest = digit;
            } else if (digit > second && digit < largest) {
                // Between the two: it becomes the new second
                second = digit;
            }
            // If digit == largest, do nothing (duplicates don't count)
        }

        return second;
    }
}