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
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        int n=inorder.length;
       return build(0,n-1,0,n-1,postorder,inorder);
    }

    private TreeNode build(int posLo, int posHi, int inLo, int inHi, int[] postorder, int[] inorder) {
        if(posLo>posHi || inLo>inHi) return null;
        int val=postorder[posHi];
        TreeNode root=new TreeNode(val);
        int r=0;
        for(int i=inLo;i<=inHi;i++) {
            if(inorder[i]==val) {
                r=i;
                break;
            }
        }
        int cnt=r-inLo;
        root.left=build(posLo,posLo+cnt-1,inLo,r-1,postorder,inorder);
        root.right=build(posLo+cnt,posHi-1,r+1,inHi,postorder,inorder);
        return root;
    }
}