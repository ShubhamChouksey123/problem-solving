class Solution {
    
    private boolean checkValidString(String s, int n, Boolean[][] memoCache, int total, int index) {

        if(total < 0) return false;
        if(index == s.length()) {
            return total == 0;
        }
        if(memoCache[total + n][index] != null) return memoCache[total + n][index];

        char c = s.charAt(index);

        if(c == '('){
            return memoCache[total + n][index] = checkValidString(s, n, memoCache, total + 1, index + 1);
        }
        else if(c == ')'){
            return memoCache[total + n][index] = checkValidString(s, n, memoCache, total - 1, index + 1);
        }
        else {
            return memoCache[total + n][index] = checkValidString(s, n, memoCache, total + 1, index + 1) 
                || checkValidString(s, n, memoCache, total - 1, index + 1)
                || checkValidString(s, n, memoCache, total, index + 1); 
        }
        
    }
    
    
    public boolean checkValidString(String s) {

        int n = s.length();
        Boolean[][] memoCache = new Boolean[2 * n + 1][n];
        

        return checkValidString(s, n, memoCache, 0, 0); 
    }
}