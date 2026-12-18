class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int n = nums.length;
        Map<Integer,Integer> map = new HashMap<>();
        for(int i = 0;i<n;i++){
            map.put(nums[i], map.getOrDefault(nums[i], 0)+1);
        }
        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b) -> {
            return (map.get(a) < map.get(b)) ? 1 : -1;
        });
        for(int keys : map.keySet()){
            pq.offer(keys);
        }
        int[] ans = new int[k];
        for(int i = 0;i<k;i++){
            ans[i] = pq.poll();
        }
        return ans;
    }
}
