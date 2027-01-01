class Solution {
    public int findCenter(int[][] edges) {
        // The center node appears in every edge, so compare the first two edges.
        if (edges[0][0] == edges[1][0] || edges[0][0] == edges[1][1]) {
            return edges[0][0];
        }
        return edges[0][1];
    }
}