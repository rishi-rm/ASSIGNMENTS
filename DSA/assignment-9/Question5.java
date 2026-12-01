import java.util.Scanner;

public class Question5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of vertices: ");
        int n = scanner.nextInt();
        int[][] graph = new int[20][20];
        int[] dist = new int[20];
        boolean[] visited = new boolean[20];

        System.out.println("Enter adjacency matrix (0 for no edge):");
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                graph[i][j] = scanner.nextInt();

        System.out.print("Enter starting vertex: ");
        int start = scanner.nextInt();
        for (int i = 0; i < n; i++) dist[i] = 99999;
        dist[start] = 0;

        for (int count = 0; count < n; count++) {
            int min = 99999;
            int u = -1;
            for (int i = 0; i < n; i++) {
                if (!visited[i] && dist[i] < min) {
                    min = dist[i];
                    u = i;
                }
            }
            if (u == -1) break;
            visited[u] = true;
            for (int v = 0; v < n; v++) {
                if (!visited[v] && graph[u][v] > 0 &&
                    dist[u] + graph[u][v] < dist[v])
                    dist[v] = dist[u] + graph[u][v];
            }
        }

        System.out.println("\nShortest distances from vertex " + start + ":");
        for (int i = 0; i < n; i++) {
            System.out.print("Vertex " + i + " : ");
            if (dist[i] == 99999) System.out.print("Unreachable");
            else System.out.print(dist[i]);
            System.out.println();
        }
    }
}
