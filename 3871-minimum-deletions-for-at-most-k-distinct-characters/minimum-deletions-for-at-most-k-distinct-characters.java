class Solution {
    public int minDeletion(String s, int k) {
        // Count how many times each lowercase letter ('a' to 'z') appears in s.
        int[] freq = new int[26];
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        // Sort frequencies in ascending order so the rarest letters come first.
        java.util.Arrays.sort(freq);

        // Keep only the k most frequent characters (indices 26 - k to 25);
        // delete all occurrences of the remaining characters before them.
        int deletions = 0;
        for (int i = 0; i < 26 - k; i++) {
            deletions += freq[i];
        }

        return deletions;
    }
}