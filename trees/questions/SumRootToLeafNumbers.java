package questions;

import java.util.ArrayList;
import java.util.List;

public class SumRootToLeafNumbers {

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
        public int sumNumbers(TreeNode root) {
            if(root==null){
                return 0;
            }
            List<Integer> list = new ArrayList<>();

            generateNum(root,0,list);
            int sum=0;
            for(int num:list){
                sum+=num;
            }

            return sum;
        }

        public void generateNum(TreeNode node, int current , List<Integer> list){
            if(node==null){
                return;
            }
            if(node.left==null && node.right==null){
                list.add(current*10+node.val);
            }

            generateNum(node.left,current*10+node.val,list);
            generateNum(node.right,current*10+node.val,list);
        }
    }
}
