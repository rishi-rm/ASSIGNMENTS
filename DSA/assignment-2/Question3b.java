import java.util.Scanner;

public class Question3b {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter value of n:");
        int n = in.nextInt();
        int[] a = new int[n - 1];
        System.out.print("Enter " + (n - 1) + " Sorted elements:");
        for (int i = 0; i < n - 1; i++) a[i] = in.nextInt();
        int low = 0, high = n - 2;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (a[mid] == mid + 1) low = mid + 1;
            else high = mid - 1;
        }
        System.out.print("Missing number = " + (low + 1));
    }
}
