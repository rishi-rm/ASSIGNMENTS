import java.util.Scanner;

public class Question4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of vertices: ");
        int n = scanner.nextInt();
        int[][] graph = new int[20][20];
        boolean[] visited = new boolean[20];

        System.out.println("Enter adjacency matrix:");
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                graph[i][j] = scanner.nextInt();

        visited[0] = true;
        int edges = 0;
        int totalCost = 0;
        System.out.println("\nEdges in MST:");

        while (edges < n - 1) {
            int min = 99999;
            int u = -1, v = -1;
            for (int i = 0; i < n; i++) {
                if (visited[i]) {
                    for (int j = 0; j < n; j++) {
                        if (!visited[j] && graph[i][j] != 0 && graph[i][j] < min) {
                            min = graph[i][j];
                            u = i;
                            v = j;
                        }
                    }
                }
            }
            if (u == -1) {
                System.out.println("MST does not exist (graph disconnected)");
                return;
            }
            System.out.println(u + " - " + v + " : " + min);
            visited[v] = true;
            totalCost += min;
            edges++;
        }
        System.out.print("Minimum Cost: " + totalCost);
    }
}
