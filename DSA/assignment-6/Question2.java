import java.util.Scanner;

public class Question2 {
    private static class Node {
        int data;
        Node next;
        Node(int data) { this.data = data; }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Node head = null;
        System.out.print("Enter number of nodes: ");
        int n = input.nextInt();
        for (int i = 0; i < n; i++) {
            System.out.print("Enter value: ");
            int value = input.nextInt();
            Node node = new Node(value);
            if (head == null) {
                head = node;
                node.next = head;
            } else {
                Node temp = head;
                while (temp.next != head) temp = temp.next;
                temp.next = node;
                node.next = head;
            }
        }
        System.out.print("Circular Linked List: ");
        if (head != null) {
            Node temp = head;
            do {
                System.out.print(temp.data + " ");
                temp = temp.next;
            } while (temp != head);
            System.out.print(head.data);
        }
    }
}
