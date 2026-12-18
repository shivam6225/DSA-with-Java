package questions;

import java.util.HashMap;
import java.util.Map;

public class ConstructBinaryTreeFromInorderandPostOrder {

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
        Map<Integer,Integer> inOrderMap = new HashMap<>();
        public TreeNode buildTree(int[] inorder, int[] postorder) {
            for(int i=0;i<inorder.length;i++){
                inOrderMap.put(inorder[i],i);
            }

            return build(inorder,postorder,0,postorder.length,0,inorder.length);
        }

        public TreeNode build(int[] inorder,int[] postorder,int ps,int pe,int is,int ie){
            if(ps>=pe || is>=ie){
                return null;
            }
            int root = postorder[pe-1];
            int index = inOrderMap.get(root);

            int rightSize = ie - index -1;

            TreeNode node = new TreeNode(root);

            //right first
            node.right = build(inorder,postorder,pe-rightSize-1,pe-1,index+1,ie);
            //left then
            node.left = build(inorder,postorder,ps,pe-rightSize-1,is,index);

            return node;
        }
    }
}
