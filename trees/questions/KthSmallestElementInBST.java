package questions;

public class KthSmallestElementInBST {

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
        int count=0;
        public int kthSmallest(TreeNode root, int k) {
            TreeNode node = inOrder(root,k);
            return node.val;
        }

        public TreeNode inOrder(TreeNode node,int k){
            if(node==null){
                return null;
            }

            TreeNode left = inOrder(node.left,k);

            if(left!=null){
                return left;
            }

            count++;

            if(count==k){
                return node;
            }

            return inOrder(node.right,k);
        }
    }
}
