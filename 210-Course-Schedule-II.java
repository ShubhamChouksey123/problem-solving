class Solution {

    private boolean dfs(List<Integer>[] adj, boolean[] inStack, boolean[] inAnswer, Deque<Integer> topologicalOrder, int node){

        if(inStack[node]) return false;
        inStack[node] = true;

        for(int neighbour : adj[node]){

            if(inAnswer[neighbour]) continue;

            if(!dfs(adj, inStack, inAnswer, topologicalOrder, neighbour)) return false;
        }
        topologicalOrder.offerFirst(node);
        inStack[node] = false;
        inAnswer[node] = true;
        return true;
    }

    public int[] findOrder(int numCourses, int[][] prerequisites) {

        List<Integer>[] adj = new ArrayList[numCourses];
        for(int i = 0 ; i < numCourses ; i++){
            adj[i] = new ArrayList<>(); 
        }

        for(int[] prerequisite : prerequisites){
            int u = prerequisite[1], v = prerequisite[0];
            adj[u].add(v);
        }

        boolean[] inStack = new boolean[numCourses];
        boolean[] inAnswer = new boolean[numCourses];
        Deque<Integer> topologicalOrder = new ArrayDeque<>();

        for(int i = 0 ; i < numCourses ; i++){
            if(!inAnswer[i]){
                if(!dfs(adj, inStack, inAnswer, topologicalOrder, i)) return new int[]{};
            }
        }
        
        int[] ans = new int[numCourses];
        for(int i = 0 ; i < numCourses ; i++){
            ans[i] = topologicalOrder.pollFirst();
        }
        return ans;


    }
}