package questions;

import java.util.*;
import java.util.List;

public class AverageOfLevelsInBinaryTree {

    public class TreeNode {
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
        public List<Double> averageOfLevels(TreeNode root) {

            List<Double> res = new ArrayList<>();

            if(root==null){
                return res;
            }

            Queue<TreeNode> queue = new LinkedList<>();

            queue.offer(root);

            while(!queue.isEmpty()){
                int levelSize=queue.size();
                double sum = 0;
                for(int i=0;i<levelSize;i++){
                    TreeNode currentNode = queue.poll();
                    sum+=currentNode.val;
                    if(currentNode.left!=null){
                        queue.offer(currentNode.left);
                    }
                    if(currentNode.right!=null){
                        queue.offer(currentNode.right);
                    }
                }

                res.add(sum/levelSize);

            }

            return res;

        }
    }
}
