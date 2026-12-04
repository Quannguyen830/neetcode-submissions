class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        int[] result = new int[numCourses];

        List<List<Integer>> graph = new ArrayList<>();
        for (int i=0; i<numCourses; i++) {
            graph.add(new ArrayList<>());
        }
        int[] indegree = new int[numCourses];

        for (int[] pre: prerequisites) {
            graph.get(pre[1]).add(pre[0]);
            indegree[pre[0]]++;
        }

        Deque<Integer> queue = new ArrayDeque<>();
        for (int i=0; i<numCourses; i++) {
            if (indegree[i] == 0) queue.addLast(i);
        }

        int counter = 0;
        while (!queue.isEmpty()) {
            int index = queue.pollFirst();
            result[counter++] = index; 

            List<Integer> list = graph.get(index);
            for (int num: list) {
                indegree[num]--;

                if (indegree[num] == 0) queue.addLast(num);
            }
        }

        if (counter == numCourses) return result;
        return new int[]{};
    }
}
