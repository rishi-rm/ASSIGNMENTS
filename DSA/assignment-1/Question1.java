import java.util.Scanner;

public class Question1 {
    public static void main(String[] args) {
        int[] a = new int[100];
        int n = 0;
        int choice;
        Scanner in = new Scanner(System.in);

        do {
            System.out.print("\n----- MENU -----\n");
            System.out.print("1. CREATE\n");
            System.out.print("2. DISPLAY\n");
            System.out.print("3. INSERT\n");
            System.out.print("4. DELETE\n");
            System.out.print("5. LINEAR SEARCH\n");
            System.out.print("6. EXIT\n");
            System.out.print("Enter your choice: ");
            choice = in.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter number of elements: ");
                    n = in.nextInt();
                    System.out.println("Enter elements:");
                    for (int i = 0; i < n; i++) {
                        a[i] = in.nextInt();
                    }
                    System.out.println("Array created successfully");
                    break;
                case 2:
                    System.out.print("Array elements are: ");
                    for (int i = 0; i < n; i++) {
                        System.out.print(a[i] + " ");
                    }
                    System.out.println();
                    break;
                case 3:
                    System.out.print("Enter position:");
                    int pos = in.nextInt();
                    System.out.print("Enter value: ");
                    int value = in.nextInt();
                    for (int i = n; i > pos; i--) {
                        a[i] = a[i - 1];
                    }
                    a[pos] = value;
                    n++;
                    System.out.println("Element inserted successfully.");
                    break;
                case 4:
                    System.out.print("Enter position to delete:");
                    pos = in.nextInt();
                    for (int i = pos; i < n - 1; i++) {
                        a[i] = a[i + 1];
                    }
                    n--;
                    System.out.println("Element deleted successfully");
                    break;
                case 5:
                    System.out.print("Enter elements to search:");
                    int key = in.nextInt();
                    int found = 0;
                    for (int i = 0; i < n; i++) {
                        if (a[i] == key) {
                            System.out.println("Element found at position " + i);
                            found = 1;
                            break;
                        }
                    }
                    if (found == 0) {
                        System.out.println("Element not found");
                    }
                    break;
                case 6:
                    System.out.println("Program ended!!");
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        } while (choice != 6);
    }
}
