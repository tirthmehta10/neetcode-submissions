class Solution {
    public int maxArea(int[] heights) {
        int left=0;
        int right=heights.length-1;
        int temp=0;
        while(left<right){
            int volume=Math.min(heights[left],heights[right])*Math.abs(left-right);
            if(heights[left]<heights[right]){
                left++;
            }
            else{
                right--;
            }
            temp=Math.max(volume,temp);
        }
        return temp;
    }
}
