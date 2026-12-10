class Solution {
    
    public boolean isInterleave(String s1, String s2, String s3, Boolean[][] memoCache, int index1, int index2) {
     
        if(index1 == s1.length() && index2 == s2.length()) return true;
        if(memoCache[index1][index2] != null) return memoCache[index1][index2];
        if(index1 == s1.length()) {
            return memoCache[index1][index2] = Objects.equals(s2.substring(index2), s3.substring(index1 + index2));
        }
        if(index2 == s2.length()) {
            return memoCache[index1][index2] = Objects.equals(s1.substring(index1), s3.substring(index1 + index2));
        }

        boolean a = false, b = false;
        if(s1.charAt(index1) == s3.charAt(index1 + index2)) {
            a = isInterleave(s1, s2, s3, memoCache, index1 + 1, index2);
        }
        if(s2.charAt(index2) == s3.charAt(index1 + index2)) {
            b = isInterleave(s1, s2, s3, memoCache, index1, index2 + 1);
        }
        return memoCache[index1][index2] = a || b;
    }
    
    public boolean isInterleave(String s1, String s2, String s3) {

        if(s1.length() + s2.length() != s3.length()) return false;
        Boolean[][] memoCache = new Boolean[s1.length() + 1][s2.length() + 1];
        return isInterleave(s1, s2, s3, memoCache, 0, 0);

    }
}