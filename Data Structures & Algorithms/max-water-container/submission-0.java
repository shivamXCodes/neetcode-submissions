class Solution {
    public int maxArea(int[] heights) {
        int totalmax = 0;
        int localmax = 0;

        int i=0,j=heights.length-1;
        while(i<j){
            int length = Math.min(heights[i],heights[j]);
           int breadth = j-i;
           localmax = length*breadth;
           if(localmax>totalmax){
            totalmax = localmax;
           }
           if(heights[i]>heights[j]){
            j--;
           }else{
            i++;
           }
        }
        return totalmax;
    }
}
