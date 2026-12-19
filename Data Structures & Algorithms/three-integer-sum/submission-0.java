class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> list = new ArrayList<>();
        int n = nums.length;
        for(int i = 0;i<n-2;i++){
            int j = i+1;
            int k = n-1;

            while(j<k){
                if(nums[j] + nums[k] == - nums[i]){
                    Integer[] arr = {nums[i],nums[j],nums[k]};
                    List<Integer> list1 = new ArrayList<>(Arrays.asList(arr));
                    if(!list.contains(list1)) list.add(list1);
                    j++;
                    k--;
                }
                else if (nums[j] + nums[k] > - nums[i]){
                    k--;
                }
                else{
                    j++;
                }
            }
        }

        return list;
    }
}
