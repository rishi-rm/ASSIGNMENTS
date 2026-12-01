import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Scanner;

public class Question4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Queue<Character> queue = new ArrayDeque<>();
        int[] frequency = new int[26];
        System.out.print("Enter number of characters: ");
        int n = input.nextInt();

        for (int i = 0; i < n; i++) {
            char ch = input.next().charAt(0);
            frequency[ch - 'a']++;
            queue.add(ch);
            while (!queue.isEmpty() && frequency[queue.peek() - 'a'] > 1) queue.remove();
            System.out.print(queue.isEmpty() ? "-1 " : queue.peek() + " ");
        }
    }
}
