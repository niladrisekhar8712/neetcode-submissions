class Solution {
    public int largestRectangleArea(int[] heights) {
        int maxArea = 0;
        int n = heights.length;
        int[] pse = prevSmaller(heights);
        int[] nse = nextSmaller(heights);
        for(int i = 0;i<n;i++){
            int ps = pse[i];
            int ns = nse[i];
            int area = (ns-1-ps)*heights[i];
            maxArea = Math.max(maxArea, area);
        }
        return maxArea;
    }
    public static int[] prevSmaller(int[] arr) {
        int n = arr.length;
        int[] res = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();   // holds indices

        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && arr[stack.peek()] >= arr[i]) {
                stack.pop();
            }
            res[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(i);
        }
        return res;
    }

    // For each i: index of the nearest element to the RIGHT that is strictly smaller.
    // n if none exists.
    public static int[] nextSmaller(int[] arr) {
        int n = arr.length;
        int[] res = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && arr[stack.peek()] >= arr[i]) {
                stack.pop();
            }
            res[i] = stack.isEmpty() ? n : stack.peek();
            stack.push(i);
        }
        return res;
    }
}
