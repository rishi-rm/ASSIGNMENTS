import java.util.Scanner;

public class Question3 {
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
        Node slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        if (slow != null) System.out.print("Middle element: " + slow.data);
        else System.out.print("List is empty");
    }
}
