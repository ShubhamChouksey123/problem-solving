class Solution {
    public int largestRectangleArea(int[] heights) {

        Deque<Integer> deque = new ArrayDeque<>();
        int maxArea = 0, n = heights.length;
        
        for(int i = 0 ; i < n ; i++){
            while(!deque.isEmpty() && heights[deque.peekLast()] > heights[i]){
                int index = deque.pollLast();
                int width = (deque.isEmpty()) ? i : i - deque.peekLast() - 1;
                int area = heights[index] * width;
                maxArea = Math.max(maxArea, area);
            }
            deque.offerLast(i);
        }

        while(!deque.isEmpty()){
            int index = deque.pollLast();
            int width = (deque.isEmpty()) ? n : n - deque.peekLast() - 1;
            int area = heights[index] * width;
            maxArea = Math.max(maxArea, area);
        }
        return maxArea;
    }
}