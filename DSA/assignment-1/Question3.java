import java.util.Scanner;

public class Question3 {
    public static void main(String[] args) {
        int[] a = new int[100];
        Scanner in = new Scanner(System.in);

        System.out.print("Enter number of elements:");
        int n = in.nextInt();
        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            a[i] = in.nextInt();
        }

        System.out.print("Enter K:");
        int k = in.nextInt();

        for (int r = 0; r < k; r++) {
            int first = a[0];
            for (int i = 0; i < n - 1; i++) {
                a[i] = a[i + 1];
            }
            a[n - 1] = first;
        }
        System.out.print("Left rotation: ");
        for (int i = 0; i < n; i++) {
            System.out.print(a[i] + " ");
        }

        System.out.print("\n\nEnter elements again for right rotation:\n");
        for (int i = 0; i < n; i++) {
            a[i] = in.nextInt();
        }
        for (int r = 0; r < k; r++) {
            int last = a[n - 1];
            for (int i = n - 1; i > 0; i--) {
                a[i] = a[i - 1];
            }
            a[0] = last;
        }
        System.out.print("Right rotation: ");
        for (int i = 0; i < n; i++) {
            System.out.print(a[i] + " ");
        }
    }
}
