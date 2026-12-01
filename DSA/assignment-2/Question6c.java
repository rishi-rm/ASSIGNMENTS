import java.util.Scanner;

public class Question6c {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int[][] A = new int[10][3], B = new int[10][3];
        int m = in.nextInt();
        for (int i = 0; i <= m; i++)
            for (int j = 0; j < 3; j++) A[i][j] = in.nextInt();
        int n = in.nextInt();
        for (int i = 0; i <= n; i++)
            for (int j = 0; j < 3; j++) B[i][j] = in.nextInt();
        System.out.println("Row Col Value");
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (A[i][1] == B[j][0]) {
                    System.out.println(A[i][0] + " " + B[j][1] + " " + (A[i][2] * B[j][2]));
                }
            }
        }
    }
}
