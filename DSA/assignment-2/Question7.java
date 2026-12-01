import java.util.Scanner;

public class Question7 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int count = 0;
        System.out.print("Enter size: ");
        int n = in.nextInt();
        int[] A = new int[n];
        System.out.print("Enter elements: ");
        for (int i = 0; i < n; i++) A[i] = in.nextInt();
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (A[i] > A[j]) count++;
            }
        }
        System.out.print("Number of inversions = " + count);
    }
}
