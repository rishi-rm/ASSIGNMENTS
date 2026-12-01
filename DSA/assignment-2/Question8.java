import java.util.Scanner;

public class Question8 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int count = 0;
        System.out.print("Enter size: ");
        int n = in.nextInt();
        int[] A = new int[n];
        System.out.print("Enter elements: ");
        for (int i = 0; i < n; i++) A[i] = in.nextInt();
        for (int i = 0; i < n; i++) {
            boolean found = false;
            for (int j = 0; j < i; j++) {
                if (A[i] == A[j]) {
                    found = true;
                    break;
                }
            }
            if (!found) count++;
        }
        System.out.print("Total distinct elements = " + count);
    }
}
