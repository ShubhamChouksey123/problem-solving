class Solution {
    
    public int lengthOfLIS(int[] nums, int[] memoCache, int index) {
        
        if(index < 0) return 0;
        if(memoCache[index] != -1) return memoCache[index];

        int lcsPreviousElement = 0;
        for(int i = index - 1 ;  i >= 0 ; i--){
            int innerLCS = lengthOfLIS(nums, memoCache, i);
            if(nums[i] < nums[index]){
                lcsPreviousElement = Math.max(lcsPreviousElement, innerLCS);
            }
        }

        memoCache[index] = 1 + lcsPreviousElement;
        return memoCache[index];
    }
    
    public int lengthOfLIS(int[] nums) {
        
        int n = nums.length;
        int[] memoCache = new int[n];
        Arrays.fill(memoCache, -1);

        lengthOfLIS(nums, memoCache, n - 1);

        int maxValue = 1;
        for(int value : memoCache){
            maxValue = Math.max(maxValue, value);
        }

        return maxValue;
    }
}