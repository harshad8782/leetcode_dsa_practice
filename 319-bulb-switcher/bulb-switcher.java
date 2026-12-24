class Solution {
    public int bulbSwitch(int n) {
        // Count of perfect squares <= n is floor(sqrt(n)).
        return (int) Math.sqrt(n);
    }
}