class Solution {

    public int sizeCount(int length) {
        
        int count = 9;
        int start = 9;
        for(int i = 1 ; i < length ; i++){
            count = count * (start);
            start --;
        }

        return count;
    }
    
    public int countNumbersWithUniqueDigits(int n) {
        if(n == 0) return 1;
        if(n == 1) return 10;

        int count = 10;
        for(int i = 2 ; i <= n ; i++){
            count += sizeCount(i);
        }
        return count;
    }
}