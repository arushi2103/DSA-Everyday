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
    public TreeNode constructMaximumBinaryTree(int[] nums) {
        
        //  find max element in array/subarray 
        //  left child is the max element in left subarray and right child is the max element in the right subarray 
        // do this recusively

        // find mac element index 
        // add it as root.val
        //recusrivecall(left subarray ,leftindex, index-1)
        //recursivecall(right suarray ,index+1, rightindex)

        int left=0, right=nums.length-1, maxIndex=0;
        return findMax(nums, left, right);
        
    }
    private TreeNode findMax(int[] nums , int left, int right){
        TreeNode node= new TreeNode();
        if(left>right)return null;
        int maxIndex=left;
        for(int i=left; i<=right; i++){
            if(nums[i]>=nums[maxIndex]){
                maxIndex=i;
            }
        }
        node.val=nums[maxIndex];
        node.left = findMax(nums,left,maxIndex-1);
        node.right=findMax(nums,maxIndex+1,right);
        return node;
    }
}