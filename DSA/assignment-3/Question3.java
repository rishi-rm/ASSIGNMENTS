import java.util.Scanner;

public class Question3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        char[] stack = new char[50];
        int top = -1;
        System.out.print("Enter expression: ");
        String exp = in.next();
        for (int i = 0; i < exp.length(); i++) {
            if (exp.charAt(i) == '(') {
                top++;
                stack[top] = '(';
            } else if (exp.charAt(i) == ')') {
                if (top == -1) {
                    System.out.print("Not Balanced");
                    return;
                }
                top--;
            }
        }
        if (top == -1) System.out.print("Balanced");
        else System.out.print("Not Balanced");
    }
}
