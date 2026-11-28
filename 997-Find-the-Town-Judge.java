class Solution {
    public int findJudge(int n, int[][] trust) {
        
        int[] inwardEdgeCount = new int[n];
        int[] outwardEdgeCount = new int[n];

        for(int[] edge : trust){
            int u = edge[0] - 1, v = edge[1] - 1;
            inwardEdgeCount[v]++;
            outwardEdgeCount[u]++;
        }

        for(int i = 0 ; i < n ; i++){
            if(inwardEdgeCount[i] == n - 1 && outwardEdgeCount[i] == 0) return i + 1;
        }
        return -1;
    }
}