package questions;

import java.util.*;

public class ConstructBinaryTreeFromPreOrderandInorder {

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
        public TreeNode buildTree(int[] preorder, int[] inorder) {
            if(preorder.length==0){
                return null;
            }

            //TreeNode node = build(preorder,inorder,0,preorder.length,0,inorder.length);

            // node.left = buildTree(Arrays.copyOfRange(preorder,1,index+1),Arrays.copyOfRange(inorder,0,index));

            // node.right = buildTree(Arrays.copyOfRange(preorder,index+1,preorder.length),Arrays.copyOfRange(inorder,index+1,inorder.length));

            return build(preorder,inorder,0,preorder.length,0,inorder.length);
        }

        public TreeNode build(int[] preorder,int[] inorder,int ps,int pe,int is,int ie){
            if(ps>=preorder.length||is>=inorder.length || ps>=pe || is>=ie ){
                return null;
            }
            int root = preorder[ps];
            int index=0;
            for(int i=is;i<ie;i++){
                if(inorder[i]==root){
                    index=i;
                }
            }

            TreeNode node = new TreeNode(root);

            int leftSize = index - is;

            node.left = build(preorder,inorder,ps+1,ps+leftSize+1,is,index);
            node.right = build(preorder,inorder,ps+leftSize+1,pe,index+1,ie);

            return node;
        }
    }

    class Solution2 {
        Map<Integer,Integer> inorderMap = new HashMap<>();
        public TreeNode buildTree(int[] preorder, int[] inorder) {
            if(preorder.length==0){
                return null;
            }

            for(int i=0;i<inorder.length;i++){
                inorderMap.put(inorder[i],i);
            }

            return build(preorder,inorder,0,preorder.length,0,inorder.length);
        }

        public TreeNode build(int[] preorder,int[] inorder,int ps,int pe,int is,int ie){
            if(ps>=preorder.length||is>=inorder.length || ps>=pe || is>=ie ){
                return null;
            }
            int root = preorder[ps];
            int index= inorderMap.get(root);

            TreeNode node = new TreeNode(root);

            int leftSize = index - is;

            node.left = build(preorder,inorder,ps+1,ps+leftSize+1,is,index);
            node.right = build(preorder,inorder,ps+leftSize+1,pe,index+1,ie);

            return node;
        }
    }
}
