class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for(int num : nums){
            set.add(num);
        }

        int longest = 0;

        for(int key : set){
            if(!set.contains(key - 1)){ // starting a seq
                int len = 1;
                while(set.contains(len + key)) len++;

                longest = Math.max(len,longest);
            }
        }
        return longest;
    }
}
