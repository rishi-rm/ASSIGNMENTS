import java.util.Scanner;

public class Question2 {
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
        System.out.print("Enter key: ");
        int key = input.nextInt();
        int count = 0;
        while (head != null && head.data == key) {
            head = head.next;
            count++;
        }
        temp = head;
        while (temp != null && temp.next != null) {
            if (temp.next.data == key) {
                temp.next = temp.next.next;
                count++;
            } else temp = temp.next;
        }
        System.out.println("Count: " + count);
        System.out.print("Updated Linked List: ");
        temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.print("NULL");
    }
}
