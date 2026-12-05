class Solution {
    public boolean validTree(int n, int[][] edges) {
        if (edges.length != n-1) return false;

        List<List<Integer>> graph = new ArrayList<>();
        for (int i=0; i<n; i++) {
            graph.add(new ArrayList<>());
        }

        for (int[] edge: edges) {
            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);
        }

        Deque<Integer> queue = new ArrayDeque<>();
        queue.addLast(0);

        boolean[] visited = new boolean[n];
        visited[0] = true;
        while (!queue.isEmpty()) {
            int num = queue.pollFirst();

            List<Integer> list = graph.get(num);
            for (int cur: list) {
                if (visited[cur]) continue;

                queue.addLast(cur);
                visited[cur] = true;
            }
        }

        int counter = 0;
        for (int i=0; i<n; i++) {
            if (visited[i]) counter++;
        }

        return counter == n;
    }
}
