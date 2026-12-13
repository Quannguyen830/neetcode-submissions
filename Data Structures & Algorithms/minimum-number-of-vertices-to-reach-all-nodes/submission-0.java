class Solution {
    public List<Integer> findSmallestSetOfVertices(int n, int[][] edges) {
        List<Integer> result = new ArrayList<>();

        boolean[] hasIncoming = new boolean[n];
        for (int[] edge: edges) {
            hasIncoming[edge[1]] = true;
        }

        for (int i=0; i<n; i++) {
            if (!hasIncoming[i]) result.add(i);
        }

        return result;
    }
}
