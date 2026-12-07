class Solution {
    
    public int longestSubarray(int[] nums) {
        
        int n = nums.length;
        int maxValue = 1;
        int[] left = new int[n];
        int[] right = new int[n];
        left[0] = 1;
        right[n - 1] = 1;
        

        for(int i = 1 ; i < n ; i++){
            if(nums[i] >= nums[i-1]){
                left[i] = left[i-1] + 1;
            }
            else{
                left[i] = 1;
            }
            maxValue = Math.max(maxValue, left[i]);
        }

        for(int i = n - 2 ; i >= 0 ; i--){
            if(nums[i] <= nums[i+1]){
                right[i] = right[i+1] + 1;
            }
            else{
                right[i] = 1;
            }
            maxValue = Math.max(maxValue, right[i]);
        }

         for(int i = 0 ; i < n ; i++){
            int l = (i > 0) ? left[i-1] : 0;
            int r = (i + 1 < n) ? right[i+1] : 0;
            if(i > 0 && i < n - 1 && nums[i-1] <= nums[i+1]){
                maxValue = Math.max(maxValue, l + 1 + r);
            }
            else{
                maxValue = Math.max(maxValue, 1 + Math.max(l, r));   
            }
        }        


        return maxValue;
    }
}