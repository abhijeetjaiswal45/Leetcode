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
    public TreeNode convertBST(TreeNode root) {
        ArrayList<TreeNode> arr=new ArrayList<>();
        revInorder(root,arr);
        if (arr.isEmpty()) return root;
        int sum=arr.get(0).val;
        for(int i=1;i<arr.size();i++) {
            int val=arr.get(i).val;
            sum+=val;
            arr.get(i).val=sum;
        }
        return root;
    }

    private void revInorder(TreeNode root, ArrayList<TreeNode> arr) {
        if(root==null) return;
        revInorder(root.right,arr);
        arr.add(root);
        revInorder(root.left,arr);
    }
}