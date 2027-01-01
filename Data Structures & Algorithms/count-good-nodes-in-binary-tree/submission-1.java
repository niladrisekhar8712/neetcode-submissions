/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    public int goodNodes(TreeNode root) {
        return helper(root, Integer.MIN_VALUE);
    }
    private int helper(TreeNode root, int pathMax){
        if(root == null) return 0;
        int max = Math.max(pathMax, root.val);
        int add = 0;
        if(max == root.val){
            add = 1;
        }
        return add + helper(root.left, max)
                    + helper(root.right, max);
            }
}
