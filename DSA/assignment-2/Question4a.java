import java.util.Scanner;

public class Question4a {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter first string: ");
        String s1 = in.nextLine();
        System.out.print("Enter second string: ");
        String s2 = in.nextLine();
        String result = s1 + s2;
        System.out.print("Concatenated String: " + result);
    }
}
