import java.util.Scanner;

public class Question1 {
    public static void main(String[] args) {
        int[] a = new int[100];
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the size of the array");
        int n = in.nextInt();
        System.out.print("Enter the elements in sorted form: ");
        for (int i = 0; i < n; i++) a[i] = in.nextInt();
        System.out.print("Enter element to search:");
        int search = in.nextInt();
        int min = 0, max = n - 1;
        while (min <= max) {
            int mid = (min + max) / 2;
            if (a[mid] == search) {
                System.out.print("Present location at: " + mid);
                return;
            }
            if (a[mid] < search) min = mid + 1;
            else max = mid - 1;
        }
        if (min > max) System.out.print("Element not found");
    }
}
