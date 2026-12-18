class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int n = nums.length;
        Map<Integer,Integer> map = new HashMap<>();
        int maxFreq = 0;
        for(int i = 0;i<n;i++){
            map.put(nums[i], map.getOrDefault(nums[i], 0)+1);
            maxFreq = Math.max(maxFreq, map.get(nums[i]));
        }
        // PriorityQueue<Integer> pq = new PriorityQueue<>((a,b) -> {
        //     return (map.get(a) < map.get(b)) ? 1 : -1;
        // });
        // for(int keys : map.keySet()){
        //     pq.offer(keys);
        // }
        // int[] ans = new int[k];
        // for(int i = 0;i<k;i++){
        //     ans[i] = pq.poll();
        // }
        // return ans;
        ArrayList<Integer>[] groupByFreq = new ArrayList[maxFreq+1];
        for(int i = 0;i<=maxFreq;i++) groupByFreq[i] = new ArrayList<>();
        for(Map.Entry<Integer, Integer> entry : map.entrySet()){
            // System.out.println(entry);
            groupByFreq[entry.getValue()].add(entry.getKey());
            // System.out.println(Arrays.deepToString(groupByFreq));
        }
        
        int m = k;
        int[] ans = new int[k];
        int j = 0;
        for(int i = maxFreq;i>0;i--){
            if(m>0){
                for(int entry : groupByFreq[i]){
                    if(m == 0) break;
                    ans[j++] = entry;
                    m--;
                }
            }
            else{
                break;
            }
        }
        return ans;
    }
}
