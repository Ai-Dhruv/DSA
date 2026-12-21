// 235. Lowest Common Ancestor of a Binary Search Tree
// Solved
// Medium
// Topics
// premium lock icon
// Companies
// Given a binary search tree (BST), find the lowest common ancestor (LCA) node of two given nodes in the BST.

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

    TreeNode ans = null;

    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {

        if(p.val > q.val){
            TreeNode temp = p;
            p = q;
            q = temp;
        }

        fun(root, p, q);

        return ans;
    }

    public void fun(TreeNode root, TreeNode p, TreeNode q){

        if(root == null){
            return;
        }

        if(root == p || root == q){
            ans = root;
            return;
        }

        if(root.val < p.val){
            fun(root.right, p, q);
        }

        else if(root.val > q.val){
            fun(root.left, p, q);
        }

        else{
            ans = root;
            return;
        }
    }
}