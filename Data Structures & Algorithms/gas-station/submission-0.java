class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int n = gas.length;

        for (int i=0; i<n; i++) {
            boolean success = tryOne(i, gas, cost, n);
            if (success) return i;
        }

        return -1;
    }

    private boolean tryOne(int start, int[] gas, int[] cost, int n) {
        int tank = 0, cur = start;
        while (cur < n) {
            tank += gas[cur];
            tank -= cost[cur];

            if (tank < 0) return false;
            
            if (cur == start-1 || (start == 0 && cur == n-1)) return true;

            if (cur == n-1) cur = 0;
            else cur++;
        } 

        return true;
    }
}
