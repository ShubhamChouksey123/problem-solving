class Solution {

    public int findChampion(int n, int[][] edges) {
        
        List<Integer>[] adj = new ArrayList[n];
        for(int i = 0 ; i < n ; i++){
            adj[i] = new ArrayList<>();
        }

        int[] inwardEdgeCount = new int[n];

        for(int[] edge : edges){
            int u = edge[0], v = edge[1];
            adj[u].add(v);
            inwardEdgeCount[v]++;
        }
        
        int count = 0, ans = -1;
        for(int start = 0 ; start < n ; start++){
            if(inwardEdgeCount[start] == 0){
                count++;
                ans = start;
            } 
        }
        
        return (count == 1) ? ans : -1;
        
    }
}