class Solution {
    public int maxProfit(int[] prices) {
        int minSoFar = prices[0];
        int maxSoFar = 0;
        int front = 0;
        int rear = 0;
        int profit = 0;

        if (prices.length == 1){
            return 0;
        }

        for(int i = 0; i < prices.length - 1; i++){
            rear = prices[i+1];
            front = prices[i];
            minSoFar = Math.min(minSoFar, front);

            profit = rear - minSoFar;

            maxSoFar = Math.max(maxSoFar, profit);

        }

        return maxSoFar;
    }
}
