class Solution {
    public int countComponents(int n, int[][] edges) {
        // a component ends when BFS is done (queue is empty). Run BFS if not visited
        
        int[] parents = new int[n];
        int[] rank = new int[n];

        for (int i=0; i<n; i++) {
            parents[i] = i;
        }

        int result = n;
        for (int[] edge: edges) {
            if (union(edge[0], edge[1], parents, rank)) result--;
        }

        return result;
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
