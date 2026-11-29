class Solution {

    private boolean isCyclicutil(Map<Integer, Set<Integer>> adj, boolean[] visited, boolean[] inStack, int node){
        
        if(visited[node]) return false;
        if(inStack[node]) return true;
        inStack[node] = true;

        Set<Integer> neighbours = adj.get(node);
        if(neighbours != null && !neighbours.isEmpty()) {

            for(Integer neighbour : neighbours){
                if(inStack[neighbour]) return true;
                if(!visited[neighbour] && isCyclicutil(adj, visited, inStack, neighbour)){
                    return true;
                }
            }    
        }

        inStack[node] = false;
        visited[node] = true;
        return false;
    }

    private boolean isCyclic(Map<Integer, Set<Integer>> adj){
        boolean[] visited = new boolean[61];
        boolean[] inStack = new boolean[61];

        Deque<Integer> deque = new ArrayDeque<>();

        for(int color = 1 ; color <= 60 ; color++){
            if(adj.containsKey(color)){
                if(isCyclicutil(adj, visited, inStack, color))
                    return true;
            }
        }
        return false;
    }
    
    
    public boolean isPrintable(int[][] targetGrid) {
        
        int n = targetGrid.length, m = targetGrid[0].length;
        // minR, maxR, minC, maxC 
        int[][] minMax = new int[61][4]; 

        for(int color = 1 ; color <= 60 ; color++){
            minMax[color][0] = Integer.MAX_VALUE;  minMax[color][2] = Integer.MAX_VALUE;
            minMax[color][1] = Integer.MIN_VALUE;  minMax[color][3] = Integer.MIN_VALUE;
            
        }

        for(int i = 0 ; i < n ; i++){
            for(int j = 0 ; j < m ; j++){
                int color = targetGrid[i][j];

                minMax[color][0] = Math.min(minMax[color][0], i);
                minMax[color][1] = Math.max(minMax[color][1], i);

                minMax[color][2] = Math.min(minMax[color][2], j);
                minMax[color][3] = Math.max(minMax[color][3], j);
            }
        }

        Map<Integer, Set<Integer>> adj = new HashMap<>();


        for(int color = 1 ; color <= 60 ; color++){
            int minR = minMax[color][0], maxR = minMax[color][1];
            int minC = minMax[color][2], maxC = minMax[color][3];

            if(minR == Integer.MAX_VALUE) continue;

            for(int i = minR ; i <= maxR ; i++){
                for(int j = minC ; j <= maxC ; j++){
                    int otherColor = targetGrid[i][j];

                    if(color == otherColor) continue;
                    adj.putIfAbsent(color, new HashSet<>());
                    adj.get(color).add(otherColor);
                }
            }
        }

        return !isCyclic(adj);
    }
}