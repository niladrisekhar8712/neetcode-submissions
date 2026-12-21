class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int n = position.length;
        int[][] posSpeed = new int[n][2];
        for(int i = 0;i<n;i++){
            posSpeed[i][0] = position[i];
            posSpeed[i][1] = speed[i];
        }
        Arrays.sort(posSpeed, (a,b) -> {
            return a[0] - b[0];
        });
        Stack<Integer> stack = new Stack<>();
        for(int i = n-1;i>=0;i--){
            if(!stack.isEmpty()){
                int[] top = posSpeed[stack.peek()];
                int topPos = top[0];
                int topSpeed = top[1];

                double topArrival = (target - topPos) / (topSpeed*(1.0));
                double currArrival = (target - posSpeed[i][0]) / (posSpeed[i][1]*(1.0));
                // System.out.println(topArrival +" "+ currArrival);
                if(currArrival > topArrival){
                    stack.push(i);
                }
            } else {
                stack.push(i);
            }
            
        }
        // System.out.println(stack);
        return stack.size();

    }
}
