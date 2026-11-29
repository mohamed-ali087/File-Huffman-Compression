package huffman;
// #TODO
public class HuffmanTree {
    TreeNode root;

    private class TreeNode {
        TreeNode parent;
        TreeNode right;
        TreeNode left;
        long freq;
        char data;
        boolean is_char;
    }
}
