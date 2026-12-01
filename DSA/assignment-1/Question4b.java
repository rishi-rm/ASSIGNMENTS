import java.util.Scanner;

public class Question4b {
    public static void main(String[] args) {
        int[][] a = new int[10][10];
        int[][] b = new int[10][10];
        int[][] c = new int[10][10];
        Scanner in = new Scanner(System.in);

        System.out.print("Enter rows and columns of first matrix:");
        int r1 = in.nextInt();
        int c1 = in.nextInt();
        System.out.println("Enter first matrix:");
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c1; j++) {
                a[i][j] = in.nextInt();
            }
        }

        System.out.print("Enter rows and columns of second matrix: ");
        int r2 = in.nextInt();
        int c2 = in.nextInt();
        if (c1 != r2) {
            System.out.print("Matrix multiplication is not possible.");
            return;
        }

        System.out.println("Enter second matrix");
        for (int i = 0; i < r2; i++) {
            for (int j = 0; j < c2; j++) {
                b[i][j] = in.nextInt();
            }
        }

        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c2; j++) {
                c[i][j] = 0;
                for (int k = 0; k < c1; k++) {
                    c[i][j] += a[i][k] * b[k][j];
                }
            }
        }

        System.out.println("Result matrix:");
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c2; j++) {
                System.out.print(c[i][j] + " ");
            }
            System.out.println();
        }
    }
}
