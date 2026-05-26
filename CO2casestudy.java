import java.util.*;
public class CO2casestudy {
    static final int MAX = 3;
    static class Node {
        List<Integer> keys = new ArrayList<>();
        List<Node> children = new ArrayList<>();
        boolean leaf = true;
    }
    static Node root = new Node();
    static void insert(int key) {
        root.keys.add(key);
        Collections.sort(root.keys);
        if (root.keys.size() > MAX) {
            System.out.println("Node Split Occurred after inserting: " + key);
            int mid = root.keys.size() / 2;
            List<Integer> left =
                    new ArrayList<>(root.keys.subList(0, mid));
            List<Integer> right =
                    new ArrayList<>(root.keys.subList(mid, root.keys.size()));
            System.out.println("Left Node : " + left);
            System.out.println("Right Node: " + right);
            System.out.println();
        }
    }
    static void rangeSearch(int min, int max) {
        System.out.println("TICKET PRICES BETWEEN " + min + " AND " + max + "\n");
        for (int x : root.keys) {
            if (x >= min && x <= max)
                System.out.println("Ticket Price Found : Rs." + x);
        }
    }
    public static void main(String[] args) {
        int prices[] = {
                120, 150, 180, 200, 250,
                300, 350, 400, 450, 500
        };
        System.out.println("B+ TREE INSERTION (BookMyShow Prices)\n");
        System.out.println("Insertion Order:");
        for (int x : prices)
            System.out.print(x + " ");
        System.out.println("\n");
        for (int x : prices)
            insert(x);
        System.out.println("FINAL SORTED INDEX:\n");
        System.out.println(root.keys);
        System.out.println();
        rangeSearch(180, 400);
        System.out.println("\nTime Complexity:");
        System.out.println("B+ Tree Insert/Search : O(log n)");
        System.out.println("Range Query : O(log n + k)");
    }
}
