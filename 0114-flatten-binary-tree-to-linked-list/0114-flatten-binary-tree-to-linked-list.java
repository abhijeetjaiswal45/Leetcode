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
    public void flatten(TreeNode root) {
        if(root==null) return;
        TreeNode a=root.left;
        TreeNode b=root.right;
        root.left=null;
        root.right=null;
        flatten(a);
        flatten(b);
        if(a!=null) {
        root.right=a;
        TreeNode last=root;
        while(last.right!=null) {
            last=last.right;
        }
            last.right=b;
        } else {
            root.right=b;
        }
    }
}