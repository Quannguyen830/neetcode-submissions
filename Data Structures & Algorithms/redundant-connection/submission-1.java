class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;
        
        int[] parents = new int[n+1];
        int[] rank = new int[n+1];

        for (int i=0; i<n+1; i++) {
            parents[i] = i;
        }

        for (int[] edge: edges) {
            if (!union(edge[0], edge[1], parents, rank)) return edge;
        }

        return new int[0];
    }

    private int find(int x, int[] parents) {
        if (parents[x] != x) {
            parents[x] = find(parents[x], parents);
        }
        return parents[x];
    }

    private boolean union(int x, int y, int[] parents, int[] rank) {
        int rootX = find(x, parents);
        int rootY = find(y, parents);

        if (rootX == rootY) return false;

        if (rank[rootX] < rank[rootY]) {
            parents[rootX] = rootY;
        } else if (rank[rootX] > rank[rootY]) {
            parents[rootY] = rootX;
        } else {
            parents[rootY] = rootX;
            rank[rootX]++;
        }

        return true;
    }
}
