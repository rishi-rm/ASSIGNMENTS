import java.util.Scanner;

public class Question1 {
    private static class Node {
        int data;
        Node next;
        Node(int data) { this.data = data; }
    }

    private static Node head;

    private static void insertBeginning(int value) {
        Node node = new Node(value);
        node.next = head;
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
    }

    private static void insertBefore(int key, int value) {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        if (head.data == key) {
            insertBeginning(value);
            return;
        }
        Node temp = head;
        while (temp.next != null && temp.next.data != key) temp = temp.next;
        if (temp.next == null) {
            System.out.println("Node not found");
            return;
        }
        Node node = new Node(value);
        node.next = temp.next;
        temp.next = node;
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
        temp.next = node;
    }

    private static void deleteBeginning() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        head = head.next;
    }

    private static void deleteEnd() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        if (head.next == null) {
            head = null;
            return;
        }
        Node temp = head;
        while (temp.next.next != null) temp = temp.next;
        temp.next = null;
    }

    private static void deleteSpecific(int key) {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        if (head.data == key) {
            deleteBeginning();
            return;
        }
        Node temp = head;
        while (temp.next != null && temp.next.data != key) temp = temp.next;
        if (temp.next == null) {
            System.out.println("Node not found");
            return;
        }
        temp.next = temp.next.next;
    }

    private static void searchNode(int key) {
        Node temp = head;
        int position = 1;
        while (temp != null) {
            if (temp.data == key) {
                System.out.println("Node found at position: " + position);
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
            System.out.print(temp.data + " -> ");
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
            System.out.print("\n3. Insert Before");
            System.out.print("\n4. Insert After");
            System.out.print("\n5. Delete Beginning");
            System.out.print("\n6. Delete End");
            System.out.print("\n7. Delete Specific Node");
            System.out.print("\n8. Search Node");
            System.out.print("\n9. Display");
            System.out.print("\n0. Exit");
            System.out.print("\nEnter choice: ");
            choice = input.nextInt();
            switch (choice) {
                case 1 -> { System.out.print("Enter value: "); value = input.nextInt(); insertBeginning(value); }
                case 2 -> { System.out.print("Enter value: "); value = input.nextInt(); insertEnd(value); }
                case 3 -> { System.out.print("Enter existing value and new value: "); key = input.nextInt(); value = input.nextInt(); insertBefore(key, value); }
                case 4 -> { System.out.print("Enter existing value and new value: "); key = input.nextInt(); value = input.nextInt(); insertAfter(key, value); }
                case 5 -> deleteBeginning();
                case 6 -> deleteEnd();
                case 7 -> { System.out.print("Enter value to delete: "); key = input.nextInt(); deleteSpecific(key); }
                case 8 -> { System.out.print("Enter value to search: "); key = input.nextInt(); searchNode(key); }
                case 9 -> display();
                case 0 -> System.out.print("Exiting...");
                default -> System.out.println("Invalid choice");
            }
        } while (choice != 0);
    }
}
