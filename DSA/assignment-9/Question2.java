import java.util.Scanner;

public class Question2 {
    private static int[][] graph = new int[20][20];
    private static boolean[] visited = new boolean[20];
    private static int n;

    private static void dfs(int v) {
        System.out.print(v + " ");
        visited[v] = true;
        for (int i = 0; i < n; i++) {
            if (graph[v][i] == 1 && !visited[i])
                dfs(i);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of vertices: ");
        n = scanner.nextInt();
        System.out.println("Enter adjacency matrix:");
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                graph[i][j] = scanner.nextInt();
        System.out.print("Enter starting vertex: ");
        int start = scanner.nextInt();
        System.out.print("DFS Traversal: ");
        dfs(start);
    }
}
