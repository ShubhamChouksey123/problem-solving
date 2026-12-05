class Solution {

    public int combinationSum4(int[] nums, int[] memoCache, int target) {

        if(target == 0) return 1;
        if(memoCache[target] != -1) return memoCache[target];
         
        int countWays = 0; 
        for(int num : nums){
            if(num <= target){
                countWays += combinationSum4(nums, memoCache, target - num);
            }
        }
        return memoCache[target] = countWays;
           
    }

    public int combinationSum4(int[] nums, int target) {

        int n = nums.length;
        int[] memoCache = new int[target + 1];
        Arrays.fill(memoCache, -1);

        return combinationSum4(nums, memoCache, target);
    }
}