import java.util.Scanner;

public class Question2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] a = new int[100];

        System.out.print("Enter size: ");
        int n = scanner.nextInt();
        System.out.print("Enter elements: ");
        for (int i = 0; i < n; i++)
            a[i] = scanner.nextInt();

        int left = 0;
        int right = n - 1;
        while (left < right) {
            int minIndex = left;
            int maxIndex = left;
            for (int i = left; i <= right; i++) {
                if (a[i] < a[minIndex])
                    minIndex = i;
                if (a[i] > a[maxIndex])
                    maxIndex = i;
            }

            int temp = a[left];
            a[left] = a[minIndex];
            a[minIndex] = temp;
            if (maxIndex == left)
                maxIndex = minIndex;

            temp = a[right];
            a[right] = a[maxIndex];
            a[maxIndex] = temp;
            left++;
            right--;
        }

        System.out.print("Sorted array: ");
        for (int i = 0; i < n; i++)
            System.out.print(a[i] + " ");
    }
}
