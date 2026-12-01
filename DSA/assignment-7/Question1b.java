import java.util.Scanner;

public class Question1b {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] a = new int[100];

        System.out.print("Enter size: ");
        int n = scanner.nextInt();

        System.out.print("Enter elements: ");
        for (int i = 0; i < n; i++)
            a[i] = scanner.nextInt();

        for (int i = 1; i < n; i++) {
            int key = a[i];
            int j = i - 1;
            while (j >= 0 && a[j] > key) {
                a[j + 1] = a[j];
                j--;
            }
            a[j + 1] = key;
        }

        System.out.print("Sorted array: ");
        for (int i = 0; i < n; i++)
            System.out.print(a[i] + " ");
    }
}
