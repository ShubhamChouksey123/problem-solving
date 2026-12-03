class Solution {

    private static final int[][] DIRECTIONS = new int[][]{
        {1, 0}, {0, 1}, {-1, 0}, {0, -1}
    };

    public int maxDistance(int[][] grid) {
        
        int n = grid.length, m = grid[0].length;
        Deque<int[]> queue = new ArrayDeque<>();

        int counLand = 0;
        for(int i = 0 ; i < n ; i++){
            for(int j = 0; j < m ; j++){
                if(grid[i][j] == 1){
                    queue.offerLast(new int[]{i, j, 0}); counLand++;
                }
            }
        }

        if(counLand == 0 || counLand == n * m) return -1;
        
        int maxDistance = 0;
        while(!queue.isEmpty()){

            int[] top = queue.pollFirst();
            int x = top[0], y = top[1], w = top[2];
            maxDistance = Math.max(maxDistance, w);

            for(int[] direction : DIRECTIONS){

                int x1 = x + direction[0];
                int y1 = y + direction[1];

                if(x1 < 0 || x1 >= n || y1 < 0 || y1 >= m) continue;
                if(grid[x1][y1] == 1) continue;

                queue.offerLast(new int[]{x1, y1, w + 1});
                grid[x1][y1] = 1;
            }
        }
        return maxDistance;
    }
}