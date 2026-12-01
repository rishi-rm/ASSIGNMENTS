import java.util.Scanner;

public class Question4 {
    public static void main(String[] args) {
        int[] a = new int[100];
        Scanner in = new Scanner(System.in);
        System.out.print("Enter number of elements:");
        int n = in.nextInt();
        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            a[i] = in.nextInt();
        }

        int start = 0, end = n - 1;
        while (start < end) {
            int temp = a[start];
            a[start] = a[end];
            a[end] = temp;
            start++;
            end--;
        }

        System.out.println("Reversed array:");
        for (int i = 0; i < n; i++) {
            System.out.print(a[i] + " ");
        }
    }
}
