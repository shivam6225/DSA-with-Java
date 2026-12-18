package questions;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

public class PathSumAtAnyNodeList {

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
        //SC : O(N)
        //TC : O(NlogN) -> if tree is balanced O(N^2)

        public List<List<Integer>> findPaths(TreeNode node,int sum){
            List<List<Integer>> paths = new ArrayList<>();
            List<Integer> path = new ArrayList<>();
            helper(node,sum,path,paths);

            return paths;
        }

        public void helper(TreeNode node , int sum , List<Integer> path , List<List<Integer>> paths){
            if(node==null){
                return;
            }

            path.add(node.val);

            if(node.val == sum && node.left==null && node.right==null){
                paths.add(new ArrayList<>(path));
            }

            else {

                helper(node.left, sum-node.val,path,paths);
                helper(node.right, sum-node.val,path,paths);
            }


            path.removeLast();

        }

    }
}
