// 100. Same Tree
// Solved
// Easy
// Topics
// premium lock icon
// Companies
// Given the roots of two binary trees p and q, write a function to check if they are the same or not.

// Two binary trees are considered the same if they are structurally identical, and the nodes have the same value.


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
    public boolean isSameTree(TreeNode p, TreeNode q) {
        return fun(p,q);
    }

    boolean fun(TreeNode root1 , TreeNode root2){
        //1.Both null
        if(root1 == null && root2 == null){
            return true;
        }
        //2.only 1 null
        if(root1 == null || root2 == null){
            return false;
        }
        //3.Value different
        if(root1.val != root2.val){
            return false;
        }
        //4.compare left-lef and right-right
        boolean r1 = fun(root1.left,root2.left);
        boolean r2 = fun(root1.right,root2.right);

        if(r1 == true && r2 == true){
            return true;
        }
        return false;
    }
}