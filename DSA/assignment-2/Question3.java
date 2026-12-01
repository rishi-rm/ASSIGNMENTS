import java.util.Scanner;

public class Question3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the value of n:");
        int n = in.nextInt();
        int[] a = new int[n - 1];
        System.out.print("Enter " + (n - 1) + " sorted elements: ");
        for (int i = 0; i < n - 1; i++) a[i] = in.nextInt();
        for (int i = 0; i < n - 1; i++) {
            if (a[i] != i + 1) {
                System.out.print("Missing number = " + (i + 1));
                return;
            }
        }
        System.out.print("Missing number = " + n);
    }
}
