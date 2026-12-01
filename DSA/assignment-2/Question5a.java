import java.util.Scanner;

public class Question5a {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter size: ");
        int n = in.nextInt();
        int[] d = new int[n];
        System.out.println("Enter diagonal elements:");
        for (int i = 0; i < n; i++) d[i] = in.nextInt();
        System.out.println("\nMatrix:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print((i == j ? d[i] : 0) + " ");
            }
            System.out.println();
        }
    }
}
