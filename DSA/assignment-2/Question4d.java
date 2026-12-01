import java.util.Scanner;

public class Question4d {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String[] s = new String[5];
        System.out.println("Enter 5 strings:");
        for (int i = 0; i < 5; i++) s[i] = in.nextLine();
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4 - i; j++) {
                if (s[j].compareTo(s[j + 1]) > 0) {
                    String temp = s[j];
                    s[j] = s[j + 1];
                    s[j + 1] = temp;
                }
            }
        }
        System.out.println("\nStrings in Alphabetical Order:");
        for (int i = 0; i < 5; i++) System.out.println(s[i]);
    }
}
