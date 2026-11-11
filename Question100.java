// 236. Lowest Common Ancestor of a Binary Tree
// Solved
// Medium
// Topics
// premium lock icon
// Companies
// Given a binary tree, find the lowest common ancestor (LCA) of two given nodes in the tree.

// According to the definition of LCA on Wikipedia: “The lowest common ancestor is defined between two nodes p and q as the lowest node in T that has both p and q as descendants (where we allow a node to be a descendant of itself).”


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
    TreeNode ans;
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        fun(root,p,q);
        return ans;
    }

    int fun(TreeNode root, TreeNode p, TreeNode q){
        if(root == null){
            return 0;
        }

        int left = fun(root.left,p,q);
        int right = fun(root.right,p,q);
        int self= 0;

        if(root==p || root==q){
            self = 1;
        }
        int total = left + right + self;

        if(total == 2 && ans == null){
            ans = root;
        }

        return total;
    }
}