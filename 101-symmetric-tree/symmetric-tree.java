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
    public boolean isSymmetric(TreeNode root) {
        if(root == null) return false;
        //root root.left root.right
        return checkk(root, root);
        
    }

    boolean checkk(TreeNode root1, TreeNode root2){
        
         if(root1 == null && root2 == null){
            return true;
        }
     
     if(root1 == null || root2 == null){
            return false;
        }
       if(root1.val != root2.val){
            return false;
        }
       return checkk(root1.left,root2.right) && checkk(root2.left,root1.right);

    }
}