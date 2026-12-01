import java.util.Scanner;

public class Question2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        char[] stack = new char[50];
        int top = -1;
        System.out.print("Enter string: ");
        String str = in.next();
        for (int i = 0; i < str.length(); i++) {
            top++;
            stack[top] = str.charAt(i);
        }
        System.out.print("Reverse: ");
        while (top != -1) {
            System.out.print(stack[top]);
            top--;
        }
    }
}
