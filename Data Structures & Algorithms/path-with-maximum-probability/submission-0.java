class Solution {
    public double maxProbability(int n, int[][] edges, double[] succProb, int start_node, int end_node) {
        List<List<double[]>> graph = new ArrayList<>();

        for (int i=0; i<n; i++) {
            graph.add(new ArrayList<>());
        }

        for (int i=0; i<edges.length; i++) {
            int[] edge = edges[i];
            
            graph.get(edge[0]).add(new double[]{edge[1], succProb[i]});
            graph.get(edge[1]).add(new double[]{edge[0], succProb[i]});
        }

        PriorityQueue<double[]> pq = new PriorityQueue<>((a, b) -> Double.compare(b[1], a[1]));
        boolean[] visited = new boolean[n];

        pq.add(new double[]{start_node, 1.0});

        while (!pq.isEmpty()) {
            double[] cur = pq.poll();
            int node = (int) cur[0];
            double prob = cur[1];

            if (visited[node]) continue;

            visited[node] = true;

            if (node == end_node) return cur[1];
            for (double[] neighbour: graph.get(node)) {
                int nextNode = (int) neighbour[0];
                if (!visited[nextNode]) pq.add(new double[]{nextNode, prob*neighbour[1]});
            }
        }

        return 0;
    }
}