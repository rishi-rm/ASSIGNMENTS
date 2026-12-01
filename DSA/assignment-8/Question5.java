import java.util.Scanner;

public class Question5 {
    private static void swap(int[] a, int i, int j) {
        int temp = a[i];
        a[i] = a[j];
        a[j] = temp;
    }

    private static void maxHeapify(int[] a, int n, int i) {
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;
        if (left < n && a[left] > a[largest]) largest = left;
        if (right < n && a[right] > a[largest]) largest = right;
        if (largest != i) {
            swap(a, i, largest);
            maxHeapify(a, n, largest);
        }
    }

    private static void minHeapify(int[] a, int n, int i) {
        int smallest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;
        if (left < n && a[left] < a[smallest]) smallest = left;
        if (right < n && a[right] < a[smallest]) smallest = right;
        if (smallest != i) {
            swap(a, i, smallest);
            minHeapify(a, n, smallest);
        }
    }

    private static void heapSortIncreasing(int[] a, int n) {
        for (int i = n / 2 - 1; i >= 0; i--) maxHeapify(a, n, i);
        for (int i = n - 1; i > 0; i--) {
            swap(a, 0, i);
            maxHeapify(a, i, 0);
        }
    }

    private static void heapSortDecreasing(int[] a, int n) {
        for (int i = n / 2 - 1; i >= 0; i--) minHeapify(a, n, i);
        for (int i = n - 1; i > 0; i--) {
            swap(a, 0, i);
            minHeapify(a, i, 0);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] a = new int[100];
        int[] b = new int[100];
        System.out.print("Enter size: ");
        int n = scanner.nextInt();
        System.out.print("Enter elements: ");
        for (int i = 0; i < n; i++) {
            a[i] = scanner.nextInt();
            b[i] = a[i];
        }
        heapSortIncreasing(a, n);
        System.out.print("Increasing order: ");
        for (int i = 0; i < n; i++) System.out.print(a[i] + " ");
        heapSortDecreasing(b, n);
        System.out.print("\nDecreasing order: ");
        for (int i = 0; i < n; i++) System.out.print(b[i] + " ");
    }
}
