class Solution {
    public int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> map = new HashMap<>();

        int maxLen = 0;
        int lastSeen = -1;
        for(int i = 0;i<s.length();i++){
            if(map.containsKey(s.charAt(i))){
                lastSeen = Math.max(map.get(s.charAt(i)),lastSeen);
                
            }
            maxLen = Math.max(maxLen, i - lastSeen);
            map.put(s.charAt(i),i);
        }
        // maxLen = Math.max(maxLen, s.length()-1 - lastSeen);
        return maxLen;
    }
}
