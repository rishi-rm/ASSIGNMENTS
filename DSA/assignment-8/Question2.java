import java.util.Scanner;

public class Question2 {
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
        return root;
    }

    private static Node searchRecursive(Node root, int key) {
        if (root == null || root.data == key) return root;
        if (key < root.data) return searchRecursive(root.left, key);
        return searchRecursive(root.right, key);
    }

    private static Node searchIterative(Node root, int key) {
        while (root != null) {
            if (root.data == key) return root;
            if (key < root.data) root = root.left;
            else root = root.right;
        }
        return null;
    }

    private static Node findMin(Node root) {
        if (root == null) return null;
        while (root.left != null) root = root.left;
        return root;
    }

    private static Node findMax(Node root) {
        if (root == null) return null;
        while (root.right != null) root = root.right;
        return root;
    }

    private static Node successor(Node root, int key) {
        Node current = searchRecursive(root, key);
        if (current == null) return null;
        if (current.right != null) return findMin(current.right);
        Node succ = null;
        while (root != null) {
            if (key < root.data) { succ = root; root = root.left; }
            else if (key > root.data) root = root.right;
            else break;
        }
        return succ;
    }

    private static Node predecessor(Node root, int key) {
        Node current = searchRecursive(root, key);
        if (current == null) return null;
        if (current.left != null) return findMax(current.left);
        Node pred = null;
        while (root != null) {
            if (key > root.data) { pred = root; root = root.right; }
            else if (key < root.data) root = root.left;
            else break;
        }
        return pred;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Node root = null;
        System.out.print("Enter number of nodes: ");
        int n = scanner.nextInt();
        System.out.print("Enter elements: ");
        for (int i = 0; i < n; i++)
            root = insert(root, scanner.nextInt());

        System.out.print("Enter value to search: ");
        int key = scanner.nextInt();
        System.out.println(searchRecursive(root, key) != null ? "Recursive: Found" : "Recursive: Not Found");
        System.out.println(searchIterative(root, key) != null ? "Non-recursive: Found" : "Non-recursive: Not Found");

        Node mn = findMin(root);
        Node mx = findMax(root);
        if (mn != null) System.out.println("Minimum: " + mn.data);
        if (mx != null) System.out.println("Maximum: " + mx.data);
        Node s = successor(root, key);
        Node p = predecessor(root, key);
        System.out.println(s != null ? "Successor: " + s.data : "No Successor");
        System.out.println(p != null ? "Predecessor: " + p.data : "No Predecessor");
    }
}
