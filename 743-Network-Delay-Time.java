class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        

        List<int[]>[] adj = new ArrayList[n];
        for(int i = 0 ; i < n ; i++){
            adj[i] = new ArrayList<>();
        }

        for(int[] time : times){
            int u = time[0] - 1, v = time[1] - 1, w = time[2];
            adj[u].add(new int[]{v, w});
        }

        int[] minDistance = new int[n];
        Arrays.fill(minDistance, Integer.MAX_VALUE);
        k--;

        Queue<int[]> minHeap = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
        minHeap.add(new int[]{k, 0});
        minDistance[k] = 0;

        while(!minHeap.isEmpty()){

            int[] top = minHeap.poll();

            int node = top[0], currentDistance = top[1];

            if(currentDistance > minDistance[node]) continue;

            for(int[] neighbourInfo : adj[node]){
                int neighbour = neighbourInfo[0];
                int neighbourDistance = currentDistance + neighbourInfo[1];

                if(neighbourDistance < minDistance[neighbour]){
                    minDistance[neighbour] = neighbourDistance;
                    minHeap.add(new int[]{neighbour, neighbourDistance});
                }
            }
        }

        int maxValue = Integer.MIN_VALUE;
        for(int dist : minDistance){
            if(dist == Integer.MAX_VALUE) return -1;
            maxValue = Math.max(maxValue, dist);
        }
        return maxValue;
    }
}