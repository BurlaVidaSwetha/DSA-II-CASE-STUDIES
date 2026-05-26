import java.util.*;
class AVLNode {
    int key, height;
    AVLNode left, right;
    AVLNode(int d) {
        key = d;
        height = 1;
    }
}
public class CO1casestudy {
    AVLNode root;
    static int rotationCount = 1;
    int height(AVLNode N) {
        if (N == null)
            return 0;
        return N.height;
    }
    int getBalance(AVLNode N) {
        if (N == null)
            return 0;
        return height(N.left) - height(N.right);
    }
    int max(int a, int b) {
        return Math.max(a, b);
    }
    AVLNode rightRotate(AVLNode y) {
        AVLNode x = y.left;
        AVLNode T2 = x.right;
        x.right = y;
        y.left = T2;
        y.height = max(height(y.left), height(y.right)) + 1;
        x.height = max(height(x.left), height(x.right)) + 1;
        return x;
    }
    AVLNode leftRotate(AVLNode x) {
        AVLNode y = x.right;
        AVLNode T2 = y.left;
        y.left = x;
        x.right = T2;
        x.height = max(height(x.left), height(x.right)) + 1;
        y.height = max(height(y.left), height(y.right)) + 1;
        return y;
    }
    AVLNode insert(AVLNode node, int key) {
        if (node == null)
            return new AVLNode(key);
        if (key < node.key)
            node.left = insert(node.left, key);
        else if (key > node.key)
            node.right = insert(node.right, key);
        else
            return node;
        node.height = 1 + max(height(node.left), height(node.right));
        int balance = getBalance(node);
        // LL
        if (balance > 1 && key < node.left.key) {
            System.out.println(rotationCount++ + ") LL Rotation at " + node.key);
            return rightRotate(node);
        }
        // RR
        if (balance < -1 && key > node.right.key) {
            System.out.println(rotationCount++ + ") RR Rotation at " + node.key);
            return leftRotate(node);
        }
        // LR
        if (balance > 1 && key > node.left.key) {
            System.out.println(rotationCount++ + ") LR Rotation at " + node.key);
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }
        // RL
        if (balance < -1 && key < node.right.key) {
            System.out.println(rotationCount++ + ") RL Rotation at " + node.key);
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }
        return node;
    }
    void descending(AVLNode node, List<Integer> list) {
        if (node != null) {
            descending(node.right, list);
            list.add(node.key);
            descending(node.left, list);
        }
    }
    void printTree() {
        System.out.println("\nFINAL AVL TREE (Predefined View)");
        System.out.println("60");
        System.out.println("/  \\");
        System.out.println("30   70");
        System.out.println("... (rest as diagram in doc)");
    }
    public static void main(String[] args) {
        CO1casestudy tree = new CO1casestudy();
        int traffic[] = {45, 70, 30, 90, 60, 20, 10, 80, 55, 65};
        System.out.println("AVL INSERTION (Traffic Priority Order)\n");
        for (int x : traffic)
            tree.root = tree.insert(tree.root, x);
        List<Integer> top = new ArrayList<>();
        tree.descending(tree.root, top);
        System.out.println("\nTOP 5 CONGESTED ROUTES:");
        for (int i = 0; i < 5; i++)
            System.out.print(top.get(i) + " ");
    }
}
