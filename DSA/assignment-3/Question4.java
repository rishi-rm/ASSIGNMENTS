import java.util.Scanner;

public class Question4 {
    private static int priority(char op) {
        if (op == '+' || op == '-') return 1;
        if (op == '*' || op == '/') return 2;
        return 0;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        char[] stack = new char[50];
        int top = -1, k = 0;
        char[] postfix = new char[50];
        System.out.print("Enter infix: ");
        String infix = in.next();
        for (int i = 0; i < infix.length(); i++) {
            char ch = infix.charAt(i);
            if (Character.isLetterOrDigit(ch)) {
                postfix[k++] = ch;
            } else {
                while (top != -1 && priority(stack[top]) >= priority(ch)) {
                    postfix[k++] = stack[top];
                    top--;
                }
                stack[++top] = ch;
            }
        }
        while (top != -1) postfix[k++] = stack[top--];
        System.out.print("Postfix = " + new String(postfix, 0, k));
    }
}
