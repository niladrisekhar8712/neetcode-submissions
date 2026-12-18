class Solution {
    public int[] productExceptSelf(int[] nums) {
        int noOfZ = 0;
        int zidx = -1;
        int n = nums.length;
        int prodExZ = 1;
        for(int i = 0;i<n;i++){
            if(nums[i] == 0){
                noOfZ ++;
                zidx = i;
            }
            else{
                prodExZ *= nums[i];
            }
        }
        int[] ans = new int[n];
        Arrays.fill(ans,0);
        if(noOfZ > 1){
            return ans;
        }
        else if(noOfZ == 1){
            ans[zidx] = prodExZ;
            return ans;
        }

        for(int i = 0;i<n;i++){
            ans[i] = prodExZ / nums[i];
        }
        return ans;
    }
}  
