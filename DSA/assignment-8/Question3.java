import java.util.Scanner;

public class Question3 {
    private static class Node {
        int data;
        Node left;
        Node right;
        Node(int value) { data = value; }
    }

    private static Node insert(Node root, int value) {
        if (root == null) return new Node(value);
        if (value < root.data) root.left = insert(root.left, value);
        else if (value > root.data) root.right = insert(root.right, value);
        else System.out.println("Duplicate not allowed");
        return root;
    }

    private static Node findMin(Node root) {
        while (root != null && root.left != null) root = root.left;
        return root;
    }

    private static Node deleteNode(Node root, int key) {
        if (root == null) return root;
        if (key < root.data) root.left = deleteNode(root.left, key);
        else if (key > root.data) root.right = deleteNode(root.right, key);
        else {
            if (root.left == null) return root.right;
            if (root.right == null) return root.left;
            Node temp = findMin(root.right);
            root.data = temp.data;
            root.right = deleteNode(root.right, temp.data);
        }
        return root;
    }

    private static int maxDepth(Node root) {
        if (root == null) return 0;
        return Math.max(maxDepth(root.left), maxDepth(root.right)) + 1;
    }

    private static int minDepth(Node root) {
        if (root == null) return 0;
        if (root.left == null) return minDepth(root.right) + 1;
        if (root.right == null) return minDepth(root.left) + 1;
        return Math.min(minDepth(root.left), minDepth(root.right)) + 1;
    }

    private static void inorder(Node root) {
        if (root == null) return;
        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Node root = null;
        System.out.print("Enter number of nodes: ");
        int n = scanner.nextInt();
        System.out.print("Enter elements: ");
        for (int i = 0; i < n; i++)
            root = insert(root, scanner.nextInt());

        System.out.print("BST: ");
        inorder(root);
        System.out.print("\nEnter value to delete: ");
        int key = scanner.nextInt();
        root = deleteNode(root, key);
        System.out.print("After deletion: ");
        inorder(root);
        System.out.println("\nMaximum Depth: " + maxDepth(root));
        System.out.println("Minimum Depth: " + minDepth(root));
    }
}
