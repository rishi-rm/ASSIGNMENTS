import java.util.Scanner;

public class Question4 {
    private static class Node {
        int data;
        Node left;
        Node right;
        Node(int value) { data = value; }
    }

    private static Node createNode(int value) {
        return new Node(value);
    }

    private static boolean isBST(Node root, long min, long max) {
        if (root == null) return true;
        if (root.data <= min || root.data >= max) return false;
        return isBST(root.left, min, root.data) &&
               isBST(root.right, root.data, max);
    }

    public static void main(String[] args) {
        Node root = createNode(50);
        root.left = createNode(30);
        root.right = createNode(70);
        root.left.left = createNode(20);
        root.left.right = createNode(40);
        root.right.left = createNode(60);
        root.right.right = createNode(80);

        if (isBST(root, Long.MIN_VALUE, Long.MAX_VALUE))
            System.out.print("Given Binary Tree is a BST");
        else
            System.out.print("Given Binary Tree is NOT a BST");
    }
}
