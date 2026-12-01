import java.util.Scanner;

public class Question4c {
    public static void main(String[] args) {
        int[][] a = new int[10][10];
        int[][] transpose = new int[10][10];
        Scanner in = new Scanner(System.in);

        System.out.print("enter rows");
        int rows = in.nextInt();
        System.out.print("Enter columns: ");
        int cols = in.nextInt();
        System.out.println("Enter matrix:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                a[i][j] = in.nextInt();
            }
        }

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                transpose[j][i] = a[i][j];
            }
        }
        System.out.println("Transpose of matrix:");
        for (int i = 0; i < cols; i++) {
            for (int j = 0; j < rows; j++) {
                System.out.print(transpose[i][j] + " ");
            }
            System.out.println();
        }
    }
}
