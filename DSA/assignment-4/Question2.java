import java.util.Scanner;

public class Question2 {
    private static final int SIZE = 5;
    private static final int[] queue = new int[SIZE];
    private static int front = -1;
    private static int rear = -1;

    private static boolean isFull() {
        return (rear + 1) % SIZE == front;
    }

    private static boolean isEmpty() {
        return front == -1;
    }

    private static void enqueue(Scanner input) {
        if (isFull()) {
            System.out.print("Full");
            return;
        }
        System.out.print("Enter: ");
        int value = input.nextInt();
        if (front == -1) front = rear = 0;
        else rear = (rear + 1) % SIZE;
        queue[rear] = value;
    }

    private static void dequeue() {
        if (isEmpty()) {
            System.out.print("Empty");
            return;
        }
        System.out.print("Deleted " + queue[front]);
        if (front == rear) front = rear = -1;
        else front = (front + 1) % SIZE;
    }

    private static void peek() {
        System.out.print(isEmpty() ? "Empty" : queue[front]);
    }

    private static void display() {
        if (isEmpty()) {
            System.out.print("Empty");
            return;
        }
        int i = front;
        while (true) {
            System.out.print(queue[i] + " ");
            if (i == rear) break;
            i = (i + 1) % SIZE;
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice;
        do {
            System.out.print("\n1 Enqueue 2 Dequeue 3 Peek 4 Display 5 Exit\n");
            choice = input.nextInt();
            switch (choice) {
                case 1 -> enqueue(input);
                case 2 -> dequeue();
                case 3 -> peek();
                case 4 -> display();
            }
        } while (choice != 5);
    }
}
