class Solution {
public:
    vector<int> twoSum(vector<int>& nums, int target) {
        std::unordered_map<int,int> mpp;
        int n = nums.size();
        for(int i = 0;i<n;i++){
            int k = target - nums[i];

            if(mpp.contains(k)){
                vector<int> ans;
                ans.push_back(mpp[k]);
                ans.push_back(i);
                return ans;
            }
            mpp[nums[i]] = i;
        }
        return *new vector<int>();
    }
};
