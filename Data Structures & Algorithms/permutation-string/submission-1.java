class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int m = s1.length();
        int n = s2.length();
        if(m > n) return false;
        int i = 0;
        int j = m-1;
        int[] freq = new int[26];
        int[] freq1 = new int[26];
        for(int k = 0;k<m;k++){
            freq[s1.charAt(k) - 'a']++;
            freq1[s2.charAt(k) - 'a']++;
        }
        // if(Arrays.equals(freq,freq1)) return true;
        while(j<n){
            if(Arrays.equals(freq,freq1)) return true;
            i++;
            j++;
            if(j<n){
                freq1[s2.charAt(i-1) - 'a']--;
                freq1[s2.charAt(j) - 'a']++;
            }
        }
        return false;
    }
}
