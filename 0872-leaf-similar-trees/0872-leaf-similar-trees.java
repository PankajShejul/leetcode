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
    public boolean leafSimilar(TreeNode root1, TreeNode root2) {
        List<Integer> val1 = new ArrayList();
        List<Integer> val2 = new ArrayList();
        dfs(root1, val1);
        dfs(root2, val2);
        return val1.equals(val2);
    }

    private void dfs(TreeNode root, List<Integer> result) {
        if(root.left==null && root.right==null) {
            result.add(root.val);
            return;
        }

        if(root.left!=null) dfs(root.left, result);
        if(root.right!=null) dfs(root.right, result);

    }
}