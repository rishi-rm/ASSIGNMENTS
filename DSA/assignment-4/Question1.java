import java.util.Scanner;

public class Question1 {
    private static final int SIZE = 5;
    private static final int[] queue = new int[SIZE];
    private static int front = -1;
    private static int rear = -1;

    private static boolean isFull() {
        return rear == SIZE - 1;
    }

    private static boolean isEmpty() {
        return front == -1 || front > rear;
    }

    private static void enqueue(Scanner input) {
        if (isFull()) {
            System.out.print("Queue overflow");
            return;
        }
        System.out.print("Enter element");
        int value = input.nextInt();
        if (front == -1) front = 0;
        queue[++rear] = value;
    }

    private static void dequeue() {
        if (isEmpty()) {
            System.out.println("Queue Underflow");
            return;
        }
        System.out.println("Deleted: " + queue[front]);
        front++;
    }

    private static void peek() {
        if (isEmpty()) System.out.print("Queue Empty");
        else System.out.print("Front element: " + queue[front]);
    }

    private static void display() {
        if (isEmpty()) {
            System.out.print("Queue Empty");
            return;
        }
        for (int i = front; i <= rear; i++) System.out.print(queue[i] + " ");
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice;
        do {
            System.out.print("\n1.Enqueue 2.Dequeue 3.Peek 4.Display 5.isEmpty 6.isFull 7.Exit\n");
            choice = input.nextInt();
            switch (choice) {
                case 1 -> enqueue(input);
                case 2 -> dequeue();
                case 3 -> peek();
                case 4 -> display();
                case 5 -> System.out.print(isEmpty() ? "Yes" : "No");
                case 6 -> System.out.print(isFull() ? "Yes" : "No");
            }
        } while (choice != 7);
    }
}
