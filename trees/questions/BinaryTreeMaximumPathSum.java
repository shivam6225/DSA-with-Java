package questions;

public class BinaryTreeMaximumPathSum {

    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode() {}
        TreeNode(int val) { this.val = val; }
        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }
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
        int maxSum = Integer.MIN_VALUE;
        public int maxPathSum(TreeNode root) {
            maxSum(root);
            return maxSum;
        }

        public int maxSum(TreeNode node){
            if(node==null) return 0;

            int leftSum = maxSum(node.left);
            int rightSum = maxSum(node.right);

            leftSum = Math.max(0,leftSum);
            rightSum = Math.max(0,rightSum);

            maxSum = Math.max(leftSum+rightSum+node.val,maxSum);

            return Math.max(leftSum,rightSum)+node.val;
        }


    }
}
