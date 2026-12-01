import java.util.Scanner;

public class Question5b {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] L = new int[n - 1], M = new int[n], U = new int[n - 1];
        for (int i = 0; i < n - 1; i++) L[i] = in.nextInt();
        for (int i = 0; i < n; i++) M[i] = in.nextInt();
        for (int i = 0; i < n - 1; i++) U[i] = in.nextInt();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == j) System.out.print(M[i] + " ");
                else if (i - j == 1) System.out.print(L[j] + " ");
                else if (j - i == 1) System.out.print(U[i] + " ");
                else System.out.print("0 ");
            }
            System.out.println();
        }
    }
}
