class Solution {
    public boolean isPalindrome(String s) {
        s= s.toLowerCase();
        s = s.replaceAll("[^a-z0-9]", "");
        char fwd;
        int i = 0, n = s.length(), j = n-1;
        char bwd;
        while(i<n){
            fwd = s.charAt(i++);
            bwd = s.charAt(j--);
            // System.out.println(fwd + " " + bwd);
            if(fwd != bwd) return false;
            
        }

        return true;
    }
    private boolean check(char c){
        return ((c > 'a' && c<'z') || c>'0' && c<'9');
    }
}
