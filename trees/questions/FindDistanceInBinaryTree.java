package questions;

public class FindDistanceInBinaryTree {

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
        public int findDistance(TreeNode root, int p, int q) {
            TreeNode parentNode = LCA(root,p,q);
            return distance(parentNode,p,0)+distance(parentNode,q,0);
        }

        public int distance(TreeNode node,int p,int dist){
            if(node==null){
                return -1;
            }
            if(node.val==p){
                return dist;
            }

            int leftD = distance(node.left,p,dist+1);
            if(leftD!=-1){
                return leftD;
            }

            return distance(node.right,p,dist+1);
        }

        public TreeNode LCA(TreeNode node , int p, int q){
            if(node==null){
                return null;
            }

            if(node.val==p || node.val==q){
                return node;
            }

            TreeNode left = LCA(node.left,p,q);
            TreeNode right= LCA(node.right,p,q);

            if(left != null && right != null){
                return node;
            }

            return left==null?right:left;
        }
    }
}
