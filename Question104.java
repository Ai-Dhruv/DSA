// 653. Two Sum IV - Input is a BST
// Solved
// Easy
// Topics
// premium lock icon
// Companies
// Given the root of a binary search tree and an integer k, return true if there exist two elements in the BST such that their sum is equal to k, or false otherwise.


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
    Stack<TreeNode>asc = new Stack<>();
    Stack<TreeNode>desc = new Stack<>();

    TreeNode getSmall(){
        if(asc.isEmpty()){
            return null;
        }

        TreeNode small = asc.peek();
        asc.pop();

        TreeNode rightChild = small.right;

        while(rightChild != null){
            asc.push(rightChild);
            rightChild = rightChild.left;
        }
        return small;
    }
    
    TreeNode getBig(){
        if(desc.isEmpty()){
            return null;
        }

        TreeNode big = desc.peek();
        desc.pop();

        TreeNode leftChild = big.left;

        while(leftChild != null){
            desc.push(leftChild);
            leftChild = leftChild.right;
        }
        return big;
    }

    public boolean findTarget(TreeNode root, int k) {
        if(root == null){
            return false;
        }
        TreeNode t = root;

        //Ascending
        while(t != null){
            asc.push(t);
            t = t.left;
        }
        t = root;

        while(t != null){
            desc.push(t);
            t = t.right;
        }

        TreeNode i = getSmall();
        TreeNode j = getBig();

        while(i != null && j != null && i != j){
            int sum  =i.val + j.val;

            if(sum == k){
                return true;
            }

            if(sum > k){
                j = getBig();
            }
            else{
                i = getSmall();
            }
        }
        return false;
    }
}