class Solution {
    public int trap(int[] height) {
        int i=0;
        int j=height.length-1;
        int leftMax=0;
        int rightMax=0;
        int total=0;
        while(i<j){
            if(height[i]<height[j]){
                leftMax=Math.max(leftMax,height[i]);
                total+=leftMax-height[i];
                i++;
            }
            else{
                rightMax=Math.max(rightMax,height[j]);
                total+=rightMax-height[j];
                j--;
            }
        }
        return total;
    }
}