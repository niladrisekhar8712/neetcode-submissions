class Solution {
public:
    bool hasDuplicate(vector<int>& nums) {
        std::set<int> *set = new std::set<int>();
        for(int& i : nums){
            if(set->contains(i)){
                return true;
            }
            set->insert(i);
        }
        return false;
    }
};