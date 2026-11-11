// 94. Binary Tree Inorder Traversal
// Solved
// Easy
// Topics
// premium lock icon
// Companies
// Given the root of a binary tree, return the inorder traversal of its nodes' values.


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
        List<Integer>ans = new ArrayList<>();

        inorder(root , ans);
        return ans;
    }

    void inorder(TreeNode root, List<Integer>ans){
        if(root == null){
            return;
        }

        inorder(root.left , ans);
        ans.add(root.val);
        inorder(root.right , ans);
    }
}/**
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
        List<Integer>ans = new ArrayList<>();

        inorder(root , ans);
        return ans;
    }

    void inorder(TreeNode root, List<Integer>ans){
        if(root == null){
            return;
        }

        inorder(root.left , ans);
        ans.add(root.val);
        inorder(root.right , ans);
    }
}