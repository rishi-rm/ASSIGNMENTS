import java.util.Scanner;

public class Question1 {
    private static final int MAX = 5;
    private static final int[] stack = new int[MAX];
    private static int top = -1;

    private static void push(Scanner in) {
        if (top == MAX - 1) {
            System.out.print("Stack is full!!!");
        } else {
            System.out.print("Enter value: ");
            int value = in.nextInt();
            top++;
            stack[top] = value;
        }
    }

    private static void pop() {
        if (top == -1) {
            System.out.print("Stack is empty!!!");
        } else {
            System.out.print("Deleted elements: " + stack[top]);
            top--;
        }
    }

    private static void peek() {
        if (top == -1) System.out.print("Stack is empty!!!");
        else System.out.print("Top element: " + stack[top]);
    }

    private static void isEmpty() {
        if (top == -1) System.out.print("Yes, Empty");
        else System.out.print("Not Empty");
    }

    private static void isFull() {
        if (top == MAX - 1) System.out.print("Yes, Full");
        else System.out.print("Not Full");
    }

    private static void display() {
        if (top == -1) System.out.print("Stack empty");
        else {
            for (int i = top; i >= 0; i--) System.out.print(stack[i] + " ");
        }
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int ch;
        do {
            System.out.print("\n1.Push\n2.Pop\n3.Peek\n4.isEmpty\n5.isFull\n6.Display\n7.Exit\n");
            ch = in.nextInt();
            switch (ch) {
                case 1: push(in); break;
                case 2: pop(); break;
                case 3: peek(); break;
                case 4: isEmpty(); break;
                case 5: isFull(); break;
                case 6: display(); break;
                case 7: break;
                default: System.out.print("Invalid");
            }
        } while (ch != 7);
    }
}
