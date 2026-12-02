package questions;

public class DiameterOfBinaryTree {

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
    class Solution {
        private int diameter = 0;
        public int diameterOfBinaryTree(TreeNode root) {
            height(root);
            return diameter-1;
        }

        public int height(TreeNode node){
            if(node==null) return 0;

            int leftHeight = height(node.left);
            int rightHeight = height(node.right);

            diameter = Math.max(diameter,leftHeight+rightHeight+1);

            return Math.max(leftHeight,rightHeight)+1;
        }
    }
}
