class Solution {
    public int findMin(int[] nums) {
        int n = nums.length;
        if(n == 1) return nums[0];
        // if(nums[0] < nums[n-1]){
        //     return nums[0];
        // }

        // if(n == 2 && nums[0] > nums[1]) return nums[1];
        int i = 0;
        int j = n-1;

        while(i<j){
            int m = (i+j) / 2;

            if(nums[m] > nums[j]){
                i = m + 1;
            }
            else{
                j = m;
            }
        }
        return nums[i];
    }
}
