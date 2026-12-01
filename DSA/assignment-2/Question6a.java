import java.util.Scanner;

public class Question6a {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int[][] a = new int[10][3], t = new int[10][3];
        System.out.print("Enter number of non-zero elements: ");
        int n = in.nextInt();
        System.out.println("Enter row col value:");
        for (int i = 0; i <= n; i++)
            for (int j = 0; j < 3; j++) a[i][j] = in.nextInt();
        t[0][0] = a[0][1]; t[0][1] = a[0][0]; t[0][2] = a[0][2];
        for (int i = 1; i <= n; i++) {
            t[i][0] = a[i][1]; t[i][1] = a[i][0]; t[i][2] = a[i][2];
        }
        System.out.println("\nTranspose Triplet:");
        for (int i = 0; i <= n; i++) {
            for (int j = 0; j < 3; j++) System.out.print(t[i][j] + " ");
            System.out.println();
        }
    }
}
