class Solution {
    public int maxArea(int[] heights) {
        int front = 0;
        int rear = heights.length - 1;
        int areaSoFar = 0;

        while(front < rear){
            int area = (rear - front) * Math.min(heights[front], heights[rear]);
            areaSoFar = Math.max(areaSoFar, area);
            if(heights[front] < heights[rear]){
                front++;
            }
            else{
                rear--;
            }
        }

        return areaSoFar;
    }
}
