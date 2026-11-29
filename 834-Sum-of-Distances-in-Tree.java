class Solution {

    private int[] ans;
    private int[] count;
    private int N;

    private void postOrder(List<Integer>[] adj, int node, int prevNode){
        for(int neighbour : adj[node]){
            if(neighbour == prevNode) continue;
            postOrder(adj, neighbour, node);
            count[node] += count[neighbour];
            ans[node] += (ans[neighbour] + count[neighbour]);
        }
    }

    private void preOrder(List<Integer>[] adj, int node, int prevNode){
        
        for(int neighbour : adj[node]){
            if(neighbour == prevNode) continue;
            ans[neighbour] = ans[node] - count[neighbour] + (N - count[neighbour]);
            preOrder(adj, neighbour, node);
        }
    }

    public int[] sumOfDistancesInTree(int n, int[][] edges) {

        
        this.ans = new int[n];
        this.count = new int[n];
        N = n;

        List<Integer>[] adj = new ArrayList[n];
        for(int i = 0 ; i < n ; i++){
            adj[i] = new ArrayList<>();
            count[i] = 1;
        }

        for(int[] edge : edges){
            adj[edge[0]].add(edge[1]);
            adj[edge[1]].add(edge[0]);
        }

        postOrder(adj, 0, -1);
        preOrder(adj, 0, -1);

        return ans;
    }
}