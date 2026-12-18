package questions;

import java.util.Queue;

public class DeserializeAndSerializeBinaryTree {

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

    public class Codec {

        //Queue<String> queue;

        // Encodes a tree to a single string.
        public String serialize(TreeNode root) {
            if(root==null){
                return "#/";
            }

            StringBuilder sb = new StringBuilder();

            sb.append(root.val);
            sb.append('/');

            sb.append(serialize(root.left));
            sb.append(serialize(root.right));

            return sb.toString();
        }

        // Decodes your encoded data to tree.
        public TreeNode deserialize(String data) {
            String[] tokens = data.split("/");

            return deserialize(tokens,new int[]{0});
        }

        public TreeNode deserialize(String[] tokens,int[] idx){
            if(idx[0]>tokens.length){
                return null;
            }
            String s = tokens[idx[0]++];
            if(s.equals("#")){
                return null;
            }

            TreeNode node = new TreeNode(Integer.parseInt(s));

            node.left = deserialize(tokens,idx);
            node.right = deserialize(tokens,idx);

            return node;
        }

    }
}
