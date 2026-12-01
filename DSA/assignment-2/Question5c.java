import java.util.Scanner;

public class Question5c {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] a = new int[n * (n + 1) / 2];
        int k = 0;
        for (int i = 0; i < n; i++)
            for (int j = 0; j <= i; j++) a[k++] = in.nextInt();
        k = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i >= j) System.out.print(a[k++] + " ");
                else System.out.print("0 ");
            }
            System.out.println();
        }
    }
}
