class Solution {
    
    private long maxTwoElementProduct(int[] nums) {
        
        long lowestValue = Integer.MAX_VALUE, secondLowestValue = Integer.MAX_VALUE;
        long highestValue = Integer.MIN_VALUE, secondHighestValue = Integer.MIN_VALUE;
        
        for(int num : nums){
            if(num > highestValue){
                secondHighestValue = highestValue;
                highestValue = num;
            }
            else if(num > secondHighestValue){
                secondHighestValue = num;
            }

            if(num < lowestValue){
                secondLowestValue = lowestValue;
                lowestValue = num;
            }
            else if(num < secondLowestValue){
                secondLowestValue = num;
            }
        }

        long a = Math.abs(lowestValue * secondLowestValue);
        long b = Math.abs(highestValue * secondHighestValue);
        long c = Math.abs(highestValue * lowestValue);

        long ans = Math.max(a, Math.max(b, c));
        return ans;
    }
    
    public long maxProduct(int[] nums) {
        long twoProduct = maxTwoElementProduct(nums);

        return twoProduct * (long)Math.pow(10, 5);
    }
}