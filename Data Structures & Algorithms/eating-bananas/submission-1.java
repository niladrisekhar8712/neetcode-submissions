class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        long i = 1;
        long j = 0L;
        for(int num : piles) j += num ;

        while(i<=j){
            long m = (i+j) >> 1;
            // System.out.println(m);
            if(canI(piles,m,h)){
                j = m-1;
            }
            else{
                i=m+1;
            }
        }

        return (int)i;
    }
    private boolean canI(int[] arr, double k, int h){
        int n = arr.length;
        int reqdHr = 0;
        for(int i = 0;i<n;i++){
            reqdHr +=(int) Math.ceil(arr[i] / k);
        }
        return reqdHr <= h;
    }
}
