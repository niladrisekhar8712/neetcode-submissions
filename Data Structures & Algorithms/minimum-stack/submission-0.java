class MinStack {
    Stack<Integer> stack;
    Stack<Integer> minSt;

    public MinStack() {
        stack = new Stack<>();
        minSt = new Stack<>();
    }
    
    public void push(int val) {
        if(!minSt.isEmpty()) minSt.push(Math.min(minSt.peek(), val));
        else{
            minSt.push(val);
        }
        stack.push(val);
    }
    
    public void pop() {
        stack.pop();
        minSt.pop();
    }
    
    public int top() {
        int ret = stack.peek();
        return ret;
    }
    
    public int getMin() {
        return minSt.peek();
    }
}
