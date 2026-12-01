import java.util.Scanner;

public class Question6b {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int[][] A = new int[10][3], B = new int[10][3], C = new int[20][3];
        int m = in.nextInt();
        for (int x = 0; x <= m; x++)
            for (int y = 0; y < 3; y++) A[x][y] = in.nextInt();
        int n = in.nextInt();
        for (int x = 0; x <= n; x++)
            for (int y = 0; y < 3; y++) B[x][y] = in.nextInt();
        C[0][0] = A[0][0]; C[0][1] = A[0][1];
        int i = 1, j = 1, k = 1;
        while (i <= m && j <= n) {
            if (A[i][0] == B[j][0] && A[i][1] == B[j][1]) {
                C[k][0] = A[i][0]; C[k][1] = A[i][1];
                C[k][2] = A[i][2] + B[j][2];
                i++; j++; k++;
            } else if (A[i][0] < B[j][0]) {
                C[k][0] = A[i][0]; C[k][1] = A[i][1]; C[k][2] = A[i][2];
                i++; k++;
            } else {
                C[k][0] = B[j][0]; C[k][1] = B[j][1]; C[k][2] = B[j][2];
                j++; k++;
            }
        }
        C[0][2] = k - 1;
        for (int x = 0; x < k; x++) {
            for (int y = 0; y < 3; y++) System.out.print(C[x][y] + " ");
            System.out.println();
        }
    }
}
