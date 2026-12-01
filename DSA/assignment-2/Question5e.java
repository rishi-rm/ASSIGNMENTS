import java.util.Scanner;

public class Question5e {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[][] b = new int[20][20];
        for (int i = 0; i < n; i++)
            for (int j = 0; j <= i; j++) b[i][j] = in.nextInt();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i >= j) System.out.print(b[i][j] + " ");
                else System.out.print(b[j][i] + " ");
            }
            System.out.println();
        }
    }
}
