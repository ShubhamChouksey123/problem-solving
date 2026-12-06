class Solution {

    public int longestSubsequence(int[] arr, int difference) {
    
        Map<Integer, Integer> seqenceLength = new TreeMap<>();
        
        for(int key : arr){
            int count =  seqenceLength.getOrDefault(key - difference, 0);
            seqenceLength.put(key, count + 1);
        }


        int maxValue = 1;
        for(int value : seqenceLength.values()){
            maxValue = Math.max(value, maxValue);
        }
        return maxValue;
    }
}