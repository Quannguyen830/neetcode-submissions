class Solution {
    public int minCostConnectPoints(int[][] points) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        pq.add(new int[]{0, 0});

        boolean[] visited = new boolean[points.length];
        int result = 0;

        while (!pq.isEmpty()) {
            int[] node = pq.poll();
            int cur = node[1];
            if (visited[cur]) continue;

            visited[cur] = true;
            result += node[0];

            for (int i=0; i<points.length; i++) {
                if (cur == i || visited[i]) continue;

                pq.add(new int[]{dist(points[i], points[cur]), i});
            }
        }

        return result;
    }

    private int dist(int[] point1, int[] point2) {
        return Math.abs(point1[0] - point2[0]) + Math.abs(point1[1] - point2[1]);
    }
}
