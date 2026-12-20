class Pair{
    int value;
    int idx;
    public Pair(int value, int idx){
        this.value = value;
        this.idx = idx;
    }
}
class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        PriorityQueue<Pair> pq = new PriorityQueue<>((a,b)->{
            return a.value < b.value ? 1 : -1;
        });
        int n = nums.length;
        int i = 0;
        int j = k-1;
        for(int x = 0;x<k;x++){
            System.out.println(nums[x]);
            pq.offer(new Pair(nums[x],x));
        }
        int y = 0;
        int[] ans = new int[n-k+1];
        System.out.println(pq.peek().value);
        while(j<n){
            while(!pq.isEmpty() && pq.peek().idx < i) {
                pq.poll();
            }
            // System.out.println(pq.peek().value);
            ans[y++] = pq.peek().value;
            i++;
            j++;
            if(j<n) pq.offer(new Pair(nums[j],j));
        }

        return ans;
    }
}
