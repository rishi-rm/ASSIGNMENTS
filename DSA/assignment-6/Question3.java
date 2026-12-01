import java.util.Scanner;

public class Question3 {
    private static class DoublyNode {
        int data;
        DoublyNode prev;
        DoublyNode next;
        DoublyNode(int data) { this.data = data; }
    }

    private static class CircularNode {
        int data;
        CircularNode next;
        CircularNode(int data) { this.data = data; }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        DoublyNode doublyHead = null;
        System.out.print("Enter number of nodes: ");
        int n = input.nextInt();
        for (int i = 0; i < n; i++) {
            int value = input.nextInt();
            DoublyNode node = new DoublyNode(value);
            if (doublyHead == null) doublyHead = node;
            else {
                DoublyNode temp = doublyHead;
                while (temp.next != null) temp = temp.next;
                temp.next = node;
                node.prev = temp;
            }
        }
        int count = 0;
        for (DoublyNode temp = doublyHead; temp != null; temp = temp.next) count++;
        System.out.print("Size of Doubly Linked List: " + count);

        CircularNode circularHead = null;
        System.out.print("\nEnter number of nodes: ");
        n = input.nextInt();
        for (int i = 0; i < n; i++) {
            int value = input.nextInt();
            CircularNode node = new CircularNode(value);
            if (circularHead == null) {
                circularHead = node;
                node.next = circularHead;
            } else {
                CircularNode temp = circularHead;
                while (temp.next != circularHead) temp = temp.next;
                temp.next = node;
                node.next = circularHead;
            }
        }
        count = 0;
        if (circularHead != null) {
            CircularNode temp = circularHead;
            do {
                count++;
                temp = temp.next;
            } while (temp != circularHead);
        }
        System.out.print("Size of Circular Linked List: " + count);
    }
}
