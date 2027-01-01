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
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> arr=new ArrayList<>();
        helper(root,arr);
        return arr;
    }

    private void helper(TreeNode root,List<Integer> arr) {
        TreeNode curr=root;
        while(curr!=null) {
            if(curr.left!=null) {
            TreeNode prec=curr.left;
            while(prec.right!=null && prec.right!=curr) {
                prec=prec.right;
            }
            if(prec.right==null) {
                prec.right=curr;
                curr=curr.left;
            }
            else {
                prec.right=null;
                arr.add(curr.val);
                curr=curr.right;
            }
        }
        else {
            arr.add(curr.val);
            curr=curr.right;
        }
     }
  }
}