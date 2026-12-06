class Solution {
    public int countComponents(int n, int[][] edges) {
        int result = 0;

        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);
        }

        boolean[] visited = new boolean[n];
        Deque<Integer> queue = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                queue.addLast(i);
                visited[i] = true;

                while (!queue.isEmpty()) {
                    int cur = queue.pollFirst();

                    List<Integer> list = graph.get(cur);
                    for (int num : list) {
                        if (visited[num])
                            continue;

                        visited[num] = true;
                        queue.addLast(num);
                    }
                }

                result++;
            }
        }

        return result;
    }
}
