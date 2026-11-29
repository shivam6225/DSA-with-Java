package questions;

import java.util.*;

public class BinaryTreeZigZagLevelOrderTraversal {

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


    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> res = new ArrayList<>();

        if(root==null){
            return res;
        }

        Deque<TreeNode> queue = new LinkedList<>();

        queue.offer(root);
        //Variable to check pattern
        boolean revOrder = false;

        while(!queue.isEmpty()){
            int levelSize=queue.size();
            List<Integer> currentLevel = new ArrayList<>(levelSize);
            for(int i=0;i<levelSize;i++){
                if(!revOrder){
                    TreeNode currentNode = queue.pollFirst();
                    currentLevel.add(currentNode.val);
                    if(currentNode.left!=null){
                        queue.addLast(currentNode.left);
                    }
                    if(currentNode.right!=null){
                        queue.addLast(currentNode.right);
                    }
                }
                else{
                    TreeNode currentNode = queue.pollLast();
                    currentLevel.add(currentNode.val);
                    if(currentNode.right!=null){
                        queue.addFirst(currentNode.right);
                    }
                    if(currentNode.left!=null){
                        queue.addFirst(currentNode.left);
                    }
                }
            }

            revOrder=!revOrder;

            res.add(currentLevel);

        }

        return res;
    }
}
