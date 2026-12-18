class Solution {
public:
    vector<vector<string>> groupAnagrams(vector<string>& strs) {
        int n = strs.size();
        std::unordered_map<string, vector<string>> mpp;
        vector<vector<string>> ans;
        for(int i = 0;i<n;i++){
            vector<int> f(26,0);
            int m = strs[i].length();
            for(int j = 0;j<m;j++){
                f[strs[i][j] - 'a']++;
            }
            string key = to_string(f[0]);
            for(int j = 1;j<26;j++){
                key += "," + to_string(f[j]);
            }

            mpp[key].push_back(strs[i]);
        }

        for(const auto& pair : mpp){
            ans.push_back(pair.second);
        }
        return ans;


    }
    
};
