package questions;

import com.sun.source.tree.Tree;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

public class PathSumAtAnyNode {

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

        public int countPaths(TreeNode node,int sum){
            List<Integer> path = new LinkedList<>();
            return helper(node,sum,path);
        }

        public int helper(TreeNode node , int sum , List<Integer> path){
            if(node==null){
                return 0;
            }

            path.add(node.val);
            int count=0;
            int pathSum=0;

//            for(int i=path.size()-1;i>=0;i++){
//
//            }

            ListIterator<Integer> itr = path.listIterator(path.size());
            while(itr.hasPrevious()){
                pathSum+= itr.previous();

                if(pathSum==sum){
                    count++;
                }
            }

            count += helper(node.left,sum,path) + helper(node.right,sum,path);

            //backtrack
            path.removeLast();

            return count;

        }

    }
}
