import java.util.Scanner;

public class Question4 {
    private static class Node {
        int data;
        Node next;
        Node(int data) { this.data = data; }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Node head = null, temp, newNode;
        System.out.print("Enter number of nodes: ");
        int n = input.nextInt();
        System.out.print("Enter elements: ");
        for (int i = 0; i < n; i++) {
            int value = input.nextInt();
            newNode = new Node(value);
            if (head == null) head = newNode;
            else {
                temp = head;
                while (temp.next != null) temp = temp.next;
                temp.next = newNode;
            }
        }
        Node prev = null, curr = head, next;
        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        head = prev;
        System.out.print("Reversed Linked List: ");
        temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.print("NULL");
    }
}
