package questions;

import java.util.*;

public class FlattenTreeToLinkedList {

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
        Queue<TreeNode> q;
        public void flatten(TreeNode root) {
            if(root==null){
                return;
            }
            q = new LinkedList<>();
            preOrder(root);

            TreeNode curr = root;
            q.poll();
            while(!q.isEmpty()){
                TreeNode next = q.poll();
                curr.left = null;
                curr.right = next;
                curr = next;
            }
        }

        public void preOrder(TreeNode node){
            if(node==null){
                return;
            }

            q.offer(node);

            preOrder(node.left);
            preOrder(node.right);
        }
    }

    class Solution2 {

        public void flatten(TreeNode root) {
            if(root==null){
                return;
            }

            TreeNode curr = root;
            while(curr!=null){
                if(curr.left!=null){
                    TreeNode  rightMost = curr.left;
                    while(rightMost.right!=null){
                        rightMost = rightMost.right;
                    }
                    rightMost.right = curr.right;
                    curr.right = curr.left;
                    curr.left = null;
                }
                curr = curr.right;
            }
        }


    }
}
