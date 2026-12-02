class Solution {
    
    public int mincostTickets(Set<Integer> travelDatest, int[] memoCache, int[] costs, int day) {
        
        if(day >= 365) return 0;
        if(memoCache[day] != -1) return memoCache[day];
        if(!travelDatest.contains(day)) return memoCache[day] = mincostTickets(travelDatest, memoCache, costs, day + 1); 

        int a = costs[0] + mincostTickets(travelDatest, memoCache, costs, day + 1);
        int b = costs[1] + mincostTickets(travelDatest, memoCache, costs, day + 7);
        int c = costs[2] + mincostTickets(travelDatest, memoCache, costs, day + 30);

        memoCache[day] = Math.min(a, Math.min(b, c));
        return memoCache[day];
    }
    
    public int mincostTickets(int[] days, int[] costs) {
        Set<Integer> travelDatest = new HashSet<>();   
        for(int day : days){
            travelDatest.add(day - 1);
        }

        int[] memoCache = new int[365];
        Arrays.fill(memoCache, -1);
        return mincostTickets(travelDatest, memoCache, costs, 0) ;

    }
}