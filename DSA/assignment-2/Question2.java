import java.util.Scanner;

public class Question2 {
    public static void main(String[] args) {
        int[] a = new int[100];
        Scanner in = new Scanner(System.in);
        System.out.print("Enter number of elements:");
        int n = in.nextInt();
        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) a[i] = in.nextInt();
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (a[i] == a[j]) {
                    for (int k = j; k < n - 1; k++) a[k] = a[k + 1];
                    n--;
                    j--;
                }
            }
        }
        System.out.println("Array after removing duplicates:");
        for (int i = 0; i < n; i++) System.out.print(a[i] + " ");
    }
}
