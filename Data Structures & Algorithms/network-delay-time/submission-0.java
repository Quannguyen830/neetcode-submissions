class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        List<List<int[]>> graph = new ArrayList<>();
        boolean[] visited = new boolean[n+1];

        for (int i=0; i<=n; i++) {
            graph.add(new ArrayList<>());
        }

        for (int i=0; i<times.length; i++) {
            int[] time = times[i];
            graph.get(time[0]).add(new int[]{time[2], time[1]});
        }

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        pq.add(new int[]{0, k});

        int result = 0;
        int counter = 0;

        while (!pq.isEmpty()) {
            int[] node = pq.poll();
            if (visited[node[1]]) continue;

            result = node[0];

            visited[node[1]] = true;
            counter++;
            for (int[] cur: graph.get(node[1])) {
                if (!visited[cur[1]]) pq.add(new int[]{(node[0] + cur[0]), cur[1]});
            }
        }

        if (counter == n) {
            return result;
        } else return -1;
    }
}
