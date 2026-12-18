class Solution {
public:
    bool isAnagram(string s, string t) {
        int n = s.length();
        int m = t.length();

        if(n != m) return false;

        char f1[26] = {0};
        char f2[26] = {0};

        for(int i = 0;i<n;i++){
            f1[s[i] - 'a']++;
            f2[t[i] - 'a']++;
        }

        for(int i = 0;i<26;i++){
            if(f1[i] != f2[i]) return false;
        }
        return true;
    }
};
