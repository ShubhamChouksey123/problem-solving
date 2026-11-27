class Solution {

    private int count;

    private void dfs(List<Integer>[] adj, int node, boolean[] visited){

        visited[node] = true;
        count++;
        for(int neighbour : adj[node]){
            if(visited[neighbour]) continue;
            dfs(adj, neighbour, visited);
        }
    }

    public int findChampion(int n, int[][] edges) {
        
        List<Integer>[] adj = new ArrayList[n];
        for(int i = 0 ; i < n ; i++){
            adj[i] = new ArrayList<>();
        }

        for(int[] edge : edges){
            int u = edge[0], v = edge[1];
            adj[u].add(v);
        }
        
        for(int start = 0 ; start < n ; start++){
            boolean[] visited = new boolean[n];
            this.count = 0;
            dfs(adj, start, visited);
            if(count == n) return start;
        }
        return -1;
    }
}