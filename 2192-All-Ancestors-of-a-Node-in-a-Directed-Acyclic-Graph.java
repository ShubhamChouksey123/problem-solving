class Solution {

    private void dfs(List<Integer>[] adj, int node, boolean[] visited, List<Integer> parents, int parent){

        for(int neighbour : adj[node]){
            if(visited[neighbour]) continue;
            visited[neighbour] = true;
            dfs(adj, neighbour, visited, parents, node);
        }
    }

    public List<List<Integer>> getAncestors(int n, int[][] edges) {

        List<Integer>[] adj = new ArrayList[n];
        for(int i = 0 ; i < n ; i++){
            adj[i] = new ArrayList<>();   
        }

        for(int[] edge : edges){
            int u = edge[0], v = edge[1];
            adj[v].add(u);
        }

        List<List<Integer>> ans = new ArrayList<>();

        for(int i = 0 ; i < n ; i++){
            List<Integer> parents = new ArrayList<>();
            boolean[] visited = new boolean[n];
            dfs(adj, i, visited, parents, -1);

            for(int start = 0 ; start < n ; start++){
                if(visited[start]) parents.add(start);
            }
            ans.add(parents);
        }
        return ans;
    }
}