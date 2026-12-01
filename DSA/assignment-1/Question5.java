import java.util.Scanner;

public class Question5 {
    public static void main(String[] args) {
        int[][] a = new int[10][10];
        Scanner in = new Scanner(System.in);

        System.out.print("Enter rows: ");
        int rows = in.nextInt();
        System.out.print("Enter columns: ");
        int cols = in.nextInt();
        System.out.println("Enter matrix:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                a[i][j] = in.nextInt();
            }
        }

        System.out.println("\nSum of each row:");
        for (int i = 0; i < rows; i++) {
            int sum = 0;
            for (int j = 0; j < cols; j++) {
                sum += a[i][j];
            }
            System.out.println("Row " + (i + 1) + " = " + sum);
        }

        System.out.println("\nSum of each column:");
        for (int j = 0; j < cols; j++) {
            int sum = 0;
            for (int i = 0; i < rows; i++) {
                sum += a[i][j];
            }
            System.out.println("Column " + (j + 1) + " = " + sum);
        }
    }
}
