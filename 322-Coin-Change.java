class Solution {
    
    public long coinChange(int[] coins, long[] memoCache, int amount) {
        
        if(amount == 0) return 0;
        if(memoCache[amount] != -1) return memoCache[amount];

        long minCoins = Integer.MAX_VALUE ;
        for(int coin : coins){
            if(coin <= amount){
                minCoins = Math.min(minCoins, 1 + coinChange(coins, memoCache, amount - coin));   
            }
        }
        memoCache[amount] = minCoins;
        return memoCache[amount];
    }
    
    public int coinChange(int[] coins, int amount) {
        
        long[] memoCache = new long[amount + 1];
        Arrays.fill(memoCache, -1);

        long minCoins = coinChange(coins, memoCache, amount);
        if(minCoins == Integer.MAX_VALUE) return -1;
        return (int)minCoins;
    }
}