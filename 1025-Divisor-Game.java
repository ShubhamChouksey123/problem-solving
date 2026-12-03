class Solution {
    
    public boolean divisorGame(int n, Boolean[] memoCache) {
        
        if(n == 1 || n == 3 || n == 5) return false;
        if(n == 2 || n == 4) return true;
        if(memoCache[n] != null) return memoCache[n];

        boolean isPossobile = false;
        for(int i = 1 ; i < n ; i++){
            if(n % i == 0) {
                boolean nextPlayer = !divisorGame(n - i, memoCache);
                isPossobile = isPossobile || nextPlayer;
            }
        }
        return memoCache[n] = isPossobile;
    }
    
    public boolean divisorGame(int n) {
        Boolean[] memoCache = new Boolean[n + 1];

        return divisorGame(n, memoCache) ;
    }
}