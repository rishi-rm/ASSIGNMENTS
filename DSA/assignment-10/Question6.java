import java.util.HashSet;
import java.util.Set;

public class Question6 {
    private static class Node {
        int data;
        Node left;
        Node right;
        Node(int value) {
            data = value;
        }
    }

    private static boolean checkDuplicate(Node root, Set<Integer> seen) {
        if (root == null) return false;
        if (!seen.add(root.data)) return true;
        return checkDuplicate(root.left, seen) ||
               checkDuplicate(root.right, seen);
    }

    public static void main(String[] args) {
        Node root = new Node(10);
        root.left = new Node(20);
        root.right = new Node(30);
        root.left.left = new Node(40);
        root.left.right = new Node(20);

        if (checkDuplicate(root, new HashSet<>()))
            System.out.print("Duplicates Found");
        else
            System.out.print("No Duplicates");
    }
}
