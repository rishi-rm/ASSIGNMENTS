import java.util.Scanner;

public class Question4e {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter an uppercase character: ");
        char ch = in.next().charAt(0);
        if (ch >= 'A' && ch <= 'Z') ch = (char) (ch + 32);
        System.out.print("Lowercase character: " + ch);
    }
}
