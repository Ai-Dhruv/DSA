// 101. Symmetric Tree
// Solved
// Easy
// Topics
// premium lock icon
// Companies
// Given the root of a binary tree, check whether it is a mirror of itself (i.e., symmetric around its center).

 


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
        return fun(root.left, root.right);
    }

    boolean fun(TreeNode root1, TreeNode root2){

    //1.If both are null
    if(root1 == null && root2 == null){
        return true;
    }
    //2.Only one is null
    if(root1 == null || root2 == null){
        return false;
    }
    //3.Value different 
    if(root1.val != root2.val){
        return false;
    }
    //4. Compare mirror sides
    boolean r1 = fun(root1.left, root2.right);
    boolean r2 = fun(root1.right, root2.left);

    if(r1 == true && r2 == true){
        return true;
    }
    return false;
    }
}