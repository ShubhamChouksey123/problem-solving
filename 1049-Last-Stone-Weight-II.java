class Solution {
    
    private int lastStoneWeightII(int[] stones, int[][] memoCache, int target, int index, int sum) {
        
        if(index == stones.length) return sum;
        if(sum > target) return 0;
        if(memoCache[index][sum] != -1) return memoCache[index][sum];

        int notTake = lastStoneWeightII(stones, memoCache, target, index + 1, sum);
        int take = 0;
        if(sum + stones[index] <= target){
            take = lastStoneWeightII(stones, memoCache, target, index + 1, sum + stones[index]);
        }
        int optimalValue = Math.max(notTake, take);
        memoCache[index][sum] = optimalValue;
        return optimalValue;
    }
    
    public int lastStoneWeightII(int[] stones) {

        int totalSum = 0, n = stones.length;
        for(int stone : stones){
            totalSum += stone;
        }
        int target = totalSum/ 2;
        int[][] memoCache = new int[n][target + 1];
        for(int[] row : memoCache){
            Arrays.fill(row, -1);
        }

        
        int maxSum = lastStoneWeightII(stones, memoCache, target, 0, 0);

        return totalSum - 2 * maxSum;
    }
}