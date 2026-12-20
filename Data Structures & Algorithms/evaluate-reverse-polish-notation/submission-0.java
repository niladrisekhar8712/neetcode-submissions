class Solution {
    public int evalRPN(String[] tokens) {
        int n = tokens.length;
        Stack<Integer> stack = new Stack<>();
        int res = 0;

        for(int i = 0;i<n;i++){
            if(isInteger(tokens[i])){
                stack.push(Integer.parseInt(tokens[i]));
            }
            else if(tokens[i].equals("+")){
                int a = stack.pop();
                int b = stack.pop();

                stack.push(b+a);
            }
            else if(tokens[i].equals("-")){
                int a = stack.pop();
                int b = stack.pop();

                stack.push(b-a);
            }
            else if(tokens[i].equals("*")){
                int a = stack.pop();
                int b = stack.pop();

                stack.push(b*a);
            }
            else if(tokens[i].equals("/")){
                int a = stack.pop();
                int b = stack.pop();

                stack.push(b/a);
            }
        }

        res = stack.pop();
        return res;
    }
    public boolean isInteger(String str) {
    if (str == null || str.isEmpty()) return false;
    try {
        Integer.parseInt(str);
        return true;
    } catch (NumberFormatException e) {
        return false;
    }
}   
}
