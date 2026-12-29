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
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        helper(root, 1, result);

        return result;
    }

    private static void helper(TreeNode root, int level, List<List<Integer>> result){
        if(root == null) return;

        if(level > result.size()){
            ArrayList<Integer> list = new ArrayList();
            list.add(root.val);
            result.add(list);
        }
        else{
            result.get(level - 1).add(root.val);
        }

        helper(root.left, level + 1, result);
        helper(root.right, level + 1, result);
    }
}