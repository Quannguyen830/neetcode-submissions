class Solution {
    public int findJudge(int n, int[][] trust) {
        boolean[] inbound = new boolean[n];
        boolean[] outbound = new boolean[n];

        for (int[] each: trust) {
            int a = each[0], b = each[1];
            inbound[b-1] = true;
            outbound[a-1] = true;
        }

        for (int i=0; i<n; i++) {
            if (inbound[i] && !outbound[i]) return i+1;
        }

        return -1;
    }
}