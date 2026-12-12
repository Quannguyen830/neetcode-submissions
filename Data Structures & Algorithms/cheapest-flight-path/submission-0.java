class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        List<List<int[]>> graph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        for (int[] flight : flights) {
            graph.get(flight[0]).add(new int[] {flight[1], flight[2]});
        }

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[1] - b[1]);
        int[] minFlights = new int[n];
        Arrays.fill(minFlights, Integer.MAX_VALUE);

        pq.add(new int[] {src, 0, 0});

        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int curNode = cur[0], cost = cur[1], flight = cur[2];
            if (cur[0] == dst)
                return cost;

            if (flight >= minFlights[curNode])
                continue;

            minFlights[curNode] = flight;

            if (flight >= k+1) continue;

            for (int[] node : graph.get(cur[0])) {
                pq.add(new int[] {node[0], node[1] + cost, flight + 1});
            }
        }

        return -1;
    }
}
