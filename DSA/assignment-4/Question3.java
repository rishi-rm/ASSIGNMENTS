import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Scanner;

public class Question3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter size: ");
        int n = input.nextInt();
        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < n; i++) queue.add(input.nextInt());

        Queue<Integer> first = new ArrayDeque<>();
        for (int i = 0; i < n / 2; i++) {
            first.add(queue.remove());
        }
        while (!first.isEmpty()) {
            System.out.print(first.remove() + " ");
            if (!queue.isEmpty()) System.out.print(queue.remove() + " ");
        }
    }
}
