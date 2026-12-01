import java.util.Scanner;

public class Question4 {
    private static class Node {
        char data;
        Node prev;
        Node next;
        Node(char data) { this.data = data; }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Node head = null;
        System.out.print("Enter number of characters: ");
        int n = input.nextInt();
        System.out.print("Enter characters: ");
        for (int i = 0; i < n; i++) {
            char ch = input.next().charAt(0);
            Node node = new Node(ch);
            if (head == null) head = node;
            else {
                Node temp = head;
                while (temp.next != null) temp = temp.next;
                temp.next = node;
                node.prev = temp;
            }
        }
        Node left = head;
        Node right = head;
        while (right != null && right.next != null) right = right.next;
        boolean palindrome = true;
        while (left != null && right != null) {
            if (left == right || left.prev == right) break;
            if (left.data != right.data) {
                palindrome = false;
                break;
            }
            left = left.next;
            right = right.prev;
        }
        System.out.print(palindrome ? "Palindrome" : "Not Palindrome");
    }
}
