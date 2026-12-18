package questions;

public class PathExistsInBinaryTree {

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
        public boolean findPath(TreeNode node , int[] arr){
            if(node==null){
                return arr.length==0;
            }

            return helper(node,arr,0);

        }

        private boolean helper(TreeNode node, int[] arr, int idx) {
            if(node==null){
                return false;
            }

            if(idx>=arr.length || node.val!=arr[idx]){
                return false;
            }

            if(node.left==null && node.right==null && idx==arr.length-1){
                return true;
            }

            return helper(node.left,arr,idx+1) || helper(node.right,arr,idx+1);
        }

    }


}
