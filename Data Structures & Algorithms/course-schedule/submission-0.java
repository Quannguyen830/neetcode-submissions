class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int i=0; i<numCourses; i++) {
            graph.add(new ArrayList<>());
        }

        int[] indegree = new int[numCourses];

        for (int[] numList: prerequisites) {
            graph.get(numList[1]).add(numList[0]);

            indegree[numList[0]]++;
        }

        Deque<Integer> queue = new ArrayDeque<>();
        for (int i=0; i<indegree.length; i++) {
            if (indegree[i] == 0) queue.addLast(i);
        }
        
        int counter = 0;
        while (!queue.isEmpty()) {
            int index = queue.pollFirst();
            counter++;

            List<Integer> list = graph.get(index);
            for (int num: list) {
                indegree[num]--;

                if (indegree[num] == 0) queue.addLast(num);
            }
        }

        return counter == numCourses;
    }
}
