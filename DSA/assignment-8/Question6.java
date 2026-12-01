import java.util.Scanner;

public class Question6 {
    private static final int[] heap = new int[100];
    private static int size = 0;

    private static void swap(int i, int j) {
        int temp = heap[i];
        heap[i] = heap[j];
        heap[j] = temp;
    }

    private static void insert(int value) {
        if (size == 100) {
            System.out.println("Priority Queue is full");
            return;
        }
        int i = size;
        heap[size] = value;
        size++;
        while (i > 0 && heap[(i - 1) / 2] < heap[i]) {
            swap(i, (i - 1) / 2);
            i = (i - 1) / 2;
        }
        System.out.println("Element inserted");
    }

    private static void deleteMax() {
        if (size == 0) {
            System.out.println("Priority Queue is empty");
            return;
        }
        System.out.println("Deleted element: " + heap[0]);
        heap[0] = heap[size - 1];
        size--;
        int i = 0;
        while (true) {
            int left = 2 * i + 1;
            int right = 2 * i + 2;
            int largest = i;
            if (left < size && heap[left] > heap[largest]) largest = left;
            if (right < size && heap[right] > heap[largest]) largest = right;
            if (largest == i) break;
            swap(i, largest);
            i = largest;
        }
    }

    private static void peek() {
        if (size == 0) System.out.println("Priority Queue is empty");
        else System.out.println("Highest priority: " + heap[0]);
    }

    private static void display() {
        if (size == 0) {
            System.out.println("Priority Queue is empty");
            return;
        }
        System.out.print("Elements: ");
        for (int i = 0; i < size; i++) System.out.print(heap[i] + " ");
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int ch;
        do {
            System.out.print("\n1. Insert");
            System.out.print("\n2. Delete");
            System.out.print("\n3. Peek");
            System.out.print("\n4. Display");
            System.out.print("\n0. Exit");
            System.out.print("\nEnter choice: ");
            ch = scanner.nextInt();
            switch (ch) {
                case 1:
                    System.out.print("Enter value: ");
                    insert(scanner.nextInt());
                    break;
                case 2: deleteMax(); break;
                case 3: peek(); break;
                case 4: display(); break;
                case 0: System.out.print("Exiting..."); break;
                default: System.out.println("Invalid choice");
            }
        } while (ch != 0);
    }
}
