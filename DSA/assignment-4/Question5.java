import java.util.ArrayDeque;
import java.util.Queue;

public class Question5 {
    private static final Queue<Integer> q1 = new ArrayDeque<>();
    private static final Queue<Integer> q2 = new ArrayDeque<>();

    private static void push(int value) {
        q2.add(value);
        while (!q1.isEmpty()) q2.add(q1.remove());
        q1.clear();
        q1.addAll(q2);
        q2.clear();
    }

    private static void pop() {
        if (q1.isEmpty()) System.out.print("Stack is Empty\n");
        else System.out.print("Popped: " + q1.remove() + "\n");
    }

    private static void peek() {
        if (q1.isEmpty()) System.out.print("Stack is Empty\n");
        else System.out.print("Top: " + q1.peek() + "\n");
    }

    private static void display() {
        if (q1.isEmpty()) {
            System.out.print("Stack is Empty\n");
            return;
        }
        for (int value : q1) System.out.print(value + " ");
        System.out.println();
    }

    public static void main(String[] args) {
        push(10); push(20); push(30);
        display(); peek(); pop(); display();
    }
}
