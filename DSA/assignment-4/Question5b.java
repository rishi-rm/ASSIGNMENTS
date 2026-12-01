import java.util.ArrayDeque;
import java.util.Queue;

public class Question5b {
    private static final Queue<Integer> queue = new ArrayDeque<>();

    private static void push(int value) {
        int n = queue.size();
        queue.add(value);
        for (int i = 0; i < n; i++) queue.add(queue.remove());
    }

    private static void pop() {
        if (queue.isEmpty()) System.out.print("Stack is Empty\n");
        else System.out.print("Popped: " + queue.remove() + "\n");
    }

    private static void peek() {
        if (queue.isEmpty()) System.out.print("Stack is Empty\n");
        else System.out.print("Top: " + queue.peek() + "\n");
    }

    private static void display() {
        if (queue.isEmpty()) {
            System.out.print("Stack is Empty\n");
            return;
        }
        for (int value : queue) System.out.print(value + " ");
        System.out.println();
    }

    public static void main(String[] args) {
        push(5); push(15); push(25);
        display(); peek(); pop(); display();
    }
}
