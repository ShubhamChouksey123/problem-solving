class Solution {
    
    private int numDecodings(String s, int[] memoCache, int start) {
        
        if(start == s.length()) return 1;
        if(memoCache[start] != -1) return memoCache[start];

        int countWays = 0;

        int oneLengthNumber = Integer.valueOf(s.substring(start, start + 1));
        if(oneLengthNumber != 0){
            countWays += numDecodings(s, memoCache, start + 1) ;
        }

        if(start + 1 < s.length()){
            int val = Integer.valueOf(s.substring(start, start + 2));
            if(val >= 10 && val <= 26){
                countWays += numDecodings(s, memoCache, start + 2) ;
            }
        }
        
        return memoCache[start] = countWays;
    }
    
    public int numDecodings(String s) {
        
        int[] memoCache = new int[s.length()];
        Arrays.fill(memoCache, -1);
    
        return numDecodings(s, memoCache, 0);

    }
}