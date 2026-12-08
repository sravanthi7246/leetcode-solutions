/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */

class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        int parentval = root.val;
        int Pval = p.val;
        int Qval = q.val;

        if(Pval<parentval && Qval<parentval){
            return lowestCommonAncestor(root.left,p,q);
        }
        if(Pval>parentval && Qval>parentval){
            return lowestCommonAncestor(root.right,p,q);
        }
        else{
            return root;
        }
        
    }
}