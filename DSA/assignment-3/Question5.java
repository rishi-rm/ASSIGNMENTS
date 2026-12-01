import java.util.Scanner;

public class Question5 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int[] stack = new int[50];
        int top = -1;
        System.out.print("Enter postfix: ");
        String post = in.next();
        for (int i = 0; i < post.length(); i++) {
            char ch = post.charAt(i);
            if (Character.isDigit(ch)) {
                stack[++top] = ch - '0';
            } else {
                int b = stack[top--];
                int a = stack[top--];
                switch (ch) {
                    case '+': stack[++top] = a + b; break;
                    case '-': stack[++top] = a - b; break;
                    case '*': stack[++top] = a * b; break;
                    case '/': stack[++top] = a / b; break;
                }
            }
        }
        System.out.print("Answer = " + stack[top]);
    }
}
