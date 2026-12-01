import java.util.Scanner;

public class Question1 {
    private static class Node {
        int data;
        Node prev;
        Node next;
        Node(int data) { this.data = data; }
    }

    private static Node head;

    private static void insertBeginning(int value) {
        Node node = new Node(value);
        node.next = head;
        if (head != null) head.prev = node;
        head = node;
    }

    private static void insertEnd(int value) {
        Node node = new Node(value);
        if (head == null) {
            head = node;
            return;
        }
        Node temp = head;
        while (temp.next != null) temp = temp.next;
        temp.next = node;
        node.prev = temp;
    }

    private static void insertAfter(int key, int value) {
        Node temp = head;
        while (temp != null && temp.data != key) temp = temp.next;
        if (temp == null) {
            System.out.println("Node not found");
            return;
        }
        Node node = new Node(value);
        node.next = temp.next;
        node.prev = temp;
        if (temp.next != null) temp.next.prev = node;
        temp.next = node;
    }

    private static void insertBefore(int key, int value) {
        Node temp = head;
        while (temp != null && temp.data != key) temp = temp.next;
        if (temp == null) {
            System.out.println("Node not found");
            return;
        }
        Node node = new Node(value);
        node.prev = temp.prev;
        node.next = temp;
        if (temp.prev != null) temp.prev.next = node;
        else head = node;
        temp.prev = node;
    }

    private static void deleteNode(int key) {
        Node temp = head;
        while (temp != null && temp.data != key) temp = temp.next;
        if (temp == null) {
            System.out.println("Node not found");
            return;
        }
        if (temp.prev != null) temp.prev.next = temp.next;
        else head = temp.next;
        if (temp.next != null) temp.next.prev = temp.prev;
        System.out.println("Node deleted");
    }

    private static void searchNode(int key) {
        Node temp = head;
        int position = 1;
        while (temp != null) {
            if (temp.data == key) {
                System.out.println("Found at position: " + position);
                return;
            }
            temp = temp.next;
            position++;
        }
        System.out.println("Node not found");
    }

    private static void display() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " <-> ");
            temp = temp.next;
        }
        System.out.println("NULL");
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice, value, key;
        do {
            System.out.print("\n1. Insert Beginning");
            System.out.print("\n2. Insert End");
            System.out.print("\n3. Insert After");
            System.out.print("\n4. Insert Before");
            System.out.print("\n5. Delete Specific Node");
            System.out.print("\n6. Search");
            System.out.print("\n7. Display");
            System.out.print("\n0. Exit");
            System.out.print("\nEnter choice: ");
            choice = input.nextInt();
            switch (choice) {
                case 1 -> { System.out.print("Enter value: "); value = input.nextInt(); insertBeginning(value); }
                case 2 -> { System.out.print("Enter value: "); value = input.nextInt(); insertEnd(value); }
                case 3 -> { System.out.print("Enter existing value and new value: "); key = input.nextInt(); value = input.nextInt(); insertAfter(key, value); }
                case 4 -> { System.out.print("Enter existing value and new value: "); key = input.nextInt(); value = input.nextInt(); insertBefore(key, value); }
                case 5 -> { System.out.print("Enter value to delete: "); key = input.nextInt(); deleteNode(key); }
                case 6 -> { System.out.print("Enter value to search: "); key = input.nextInt(); searchNode(key); }
                case 7 -> display();
                case 0 -> System.out.print("Exiting...");
                default -> System.out.println("Invalid choice");
            }
        } while (choice != 0);
    }
}
