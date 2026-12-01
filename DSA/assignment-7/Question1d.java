import java.util.Scanner;

public class Question1d {
    private static void merge(int[] a, int low, int mid, int high) {
        int[] temp = new int[100];
        int i = low;
        int j = mid + 1;
        int k = low;

        while (i <= mid && j <= high) {
            if (a[i] < a[j])
                temp[k++] = a[i++];
            else
                temp[k++] = a[j++];
        }
        while (i <= mid)
            temp[k++] = a[i++];
        while (j <= high)
            temp[k++] = a[j++];

        for (int x = low; x <= high; x++)
            a[x] = temp[x];
    }

    private static void mergeSort(int[] a, int low, int high) {
        if (low < high) {
            int mid = (low + high) / 2;
            mergeSort(a, low, mid);
            mergeSort(a, mid + 1, high);
            merge(a, low, mid, high);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] a = new int[100];

        System.out.print("Enter size: ");
        int n = scanner.nextInt();
        System.out.print("Enter elements: ");
        for (int i = 0; i < n; i++)
            a[i] = scanner.nextInt();

        mergeSort(a, 0, n - 1);
        System.out.print("Sorted array: ");
        for (int i = 0; i < n; i++)
            System.out.print(a[i] + " ");
    }
}
