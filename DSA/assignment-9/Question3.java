import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class Question3 {
    private static class Edge {
        int u, v, weight;
        Edge(int u, int v, int weight) {
            this.u = u;
            this.v = v;
            this.weight = weight;
        }
    }

    private static int[] parent;

    private static int findParent(int x) {
        if (parent[x] == x) return x;
        parent[x] = findParent(parent[x]);
        return parent[x];
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of vertices: ");
        int n = scanner.nextInt();
        System.out.print("Enter number of edges: ");
        int e = scanner.nextInt();

        if (n < 1 || n > 20 || e < 0) {
            System.out.print("Invalid input");
            return;
        }

        ArrayList<Edge> edges = new ArrayList<>();
        System.out.println("Enter edges (u v weight):");
        for (int i = 0; i < e; i++)
            edges.add(new Edge(scanner.nextInt(), scanner.nextInt(), scanner.nextInt()));

        Collections.sort(edges, Comparator.comparingInt(edge -> edge.weight));
        parent = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;

        int totalCost = 0;
        int count = 0;
        System.out.println("\nMinimum Spanning Tree:");
        for (Edge edge : edges) {
            if (edge.u < 0 || edge.u >= n || edge.v < 0 || edge.v >= n) {
                System.out.print("Invalid vertex number");
                return;
            }
            int p1 = findParent(edge.u);
            int p2 = findParent(edge.v);
            if (p1 != p2) {
                System.out.println(edge.u + " - " + edge.v + " : " + edge.weight);
                parent[p1] = p2;
                totalCost += edge.weight;
                count++;
            }
            if (count == n - 1) break;
        }

        if (count == n - 1) System.out.print("\nMinimum Cost = " + totalCost);
        else System.out.print("\nMST is not possible");
    }
}
