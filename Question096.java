// 103. Binary Tree Zigzag Level Order Traversal
// Solved
// Medium
// Topics
// premium lock icon
// Companies
// Given the root of a binary tree, return the zigzag level order traversal of its nodes' values. (i.e., from left to right, then right to left for the next level and alternate between).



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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> res = new ArrayList<>();
        if (root == null){
            return res;
        }
        
        Queue<TreeNode> q = new LinkedList<>();
        boolean leftToRight = true;
        q.add(root);

        while (!q.isEmpty()) {
            int lvlSize = q.size();
            List<Integer> tmp = new ArrayList<>();

            // Create lvlSize positions
            for (int i = 0; i < lvlSize; i++){
                tmp.add(0);
            }

            int first = 0;
            int last = lvlSize - 1;

            while (lvlSize-- > 0){
                TreeNode t = q.poll();

                if (leftToRight){
                    tmp.set(first, t.val);
                    first++;
                }
                else{
                    tmp.set(last, t.val);
                    last--;
                }


                if (t.left != null){
                    q.add(t.left);
                }
                if (t.right != null){
                    q.add(t.right);
                }
            }
            res.add(tmp);
            leftToRight = ! leftToRight;
        }
        return res;
    }
}
