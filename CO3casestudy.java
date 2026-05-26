import java.util.*;
class Edge implements Comparable<Edge> {
    char src, dest;
    int weight;
    Edge(char s, char d, int w) {
        src = s;
        dest = d;
        weight = w;
    }
    public int compareTo(Edge e) {
        return this.weight - e.weight;
    }
}
public class CO3casestudy {
    static int find(int parent[], int i) {
        if (parent[i] == i)
            return i;
        return find(parent, parent[i]);
    }
    static void union(int parent[], int x, int y) {
        int xset = find(parent, x);
        int yset = find(parent, y);
        parent[xset] = yset;
    }
    static void printGraphDiagram() {
        System.out.println("\nTESLA EV STATION CONNECTIVITY GRAPH\n");
        System.out.println("                 A                ");
        System.out.println("              /     \\            ");
        System.out.println("           4 /       \\ 8         ");
        System.out.println("            /         \\          ");
        System.out.println("           B --------- C         ");
        System.out.println("           |  \\        |         ");
        System.out.println("         6 |   \\7      | 5       ");
        System.out.println("           |    \\      |         ");
        System.out.println("           |     \\     |         ");
        System.out.println("           E --------- D         ");
        System.out.println("                3                ");
        System.out.println("                |                ");
        System.out.println("                | 2              ");
        System.out.println("                |                ");
        System.out.println("                F                ");
    }
    public static void main(String[] args) {
        Edge edges[] = {
            new Edge('A', 'B', 4),
            new Edge('B', 'C', 6),
            new Edge('C', 'D', 5),
            new Edge('D', 'E', 3),
            new Edge('E', 'F', 2),
            new Edge('A', 'C', 8),
            new Edge('B', 'E', 7)
        };
        Arrays.sort(edges);
        int parent[] = new int[6];
        for (int i = 0; i < 6; i++)
            parent[i] = i;
        int total = 0;
        System.out.println("KRUSKAL MST (Tesla EV Charging Network)\n");
        System.out.println("Simulation Output:\n");
        System.out.println("Edges Sorted by Weight:\n");
        for (Edge e : edges) {
            System.out.println(e.src + " - " + e.dest + " : " + e.weight);
        }
        System.out.println("\nMST Connections Selected:\n");
        for (Edge e : edges) {
            int x = find(parent, e.src - 'A');
            int y = find(parent, e.dest - 'A');
            if (x != y) {
                System.out.println("Selected : " + e.src + " - " + e.dest + " = " + e.weight);
                total += e.weight;
                union(parent, x, y);
            } else {
                System.out.println("Rejected (Cycle) : " + e.src + " - " + e.dest);
            }
        }
        printGraphDiagram();
        System.out.println("\nFinal Minimum Cost = " + total);
        System.out.println("\nTime Complexity:");
        System.out.println("Edge Sorting : O(E log E)");
        System.out.println("Kruskal MST : O(E log E)");
    }
}
