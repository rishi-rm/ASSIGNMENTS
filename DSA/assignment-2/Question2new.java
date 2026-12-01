import java.util.Scanner;

public class Question2new {
    public static void main(String[] args) {
        int[] a = new int[100];
        Scanner in = new Scanner(System.in);
        System.out.print("Enter how many numbers you want to enter:");
        int n = in.nextInt();
        System.out.print("Enter numbers:");
        for (int i = 0; i < n; i++) a[i] = in.nextInt();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (a[j] > a[j + 1]) {
                    int temp = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = temp;
                }
            }
        }
        System.out.print("sorted arrat:");
        for (int i = 0; i < n; i++) System.out.print(a[i] + " ");
    }
}
