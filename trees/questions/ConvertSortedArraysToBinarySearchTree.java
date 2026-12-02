package questions;

public class ConvertSortedArraysToBinarySearchTree {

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
        public TreeNode sortedArrayToBST(int[] nums) {
            return insert(nums,0,nums.length-1);
        }

        public TreeNode insert(int[] nums ,int low,int high){
            if(low>high) return null;
            int mid = low+(high-low)/2;

            TreeNode node = new TreeNode(nums[mid]);

            node.left = insert(nums,low,mid-1);
            node.right = insert(nums,mid+1,high);

            return node;
        }
    }
}
