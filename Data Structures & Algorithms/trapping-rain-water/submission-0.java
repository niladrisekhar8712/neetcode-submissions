class Solution {
    public int trap(int[] height) {
        int n = height.length;
        int[] leftmax = new int[n];
        int[] rightmax = new int[n];

        for(int i = 0;i<n;i++){
            if(i>0) leftmax[i] = Math.max(leftmax[i-1], height[i]);
            else leftmax[i] = height[i];

            if(i>0) rightmax[n-1-i] = Math.max(rightmax[n-i], height[n-i-1]);
            else rightmax[n-1-i] = height[n-1-i];
        }
        // System.out.println(Arrays.toString(leftmax));
        // System.out.println(Arrays.toString(rightmax));
        int water = 0;
        for(int i = 1;i<n-1;i++){
            if(height[i] < leftmax[i] && height[i] < rightmax[i]){
                water += Math.min(leftmax[i], rightmax[i]) - height[i];
            }
        }
        return water;
    }
}
