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
    public boolean hasPathSum(TreeNode root, int targetSum) {
        
           return helper(root,targetSum);
    }

    boolean helper(TreeNode root,int remaining){

        if(root==null) return false;

        remaining = remaining - root.val;
        if(remaining == 0 && root.left==null && root.right==null) return true;

        boolean left = helper(root.left, remaining);
        boolean right = helper(root.right, remaining);

        return left || right;
    }
}