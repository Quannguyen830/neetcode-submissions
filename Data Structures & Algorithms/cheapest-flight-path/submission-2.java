class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        int[] prices = new int[n];
        Arrays.fill(prices, 1001);
        prices[src] = 0;

        for (int i=0; i<=k; i++) {
            int[] snap = prices.clone();
            for (int[] f: flights) {
                int u = f[0], v = f[1], p = f[2];
                if (prices[u] == 1001) continue;
                snap[v] = Math.min(prices[v], prices[u] + p); 
            }
            prices = snap;
        } 

        return prices[dst] == 1001 ? -1 : prices[dst];
    }
}
