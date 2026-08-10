import java.util.Scanner;
import java.util.Stack;
import java.util.Queue;
import java.util.LinkedList;

class Node {
    int data;
    Node left;
    Node right;

    Node(int data) {
        this.data = data;
    }
}

class BST4 {

    Node root;

    // Insert without recursion
    void insert(int value) {

        Node newNode = new Node(value);

        if (root == null) {
            root = newNode;
            return;
        }

        Node current = root;

        while (true) {

            if (value < current.data) {

                if (current.left == null) {
                    current.left = newNode;
                    return;
                }

                current = current.left;
            }

            else if (value > current.data) {

                if (current.right == null) {
                    current.right = newNode;
                    return;
                }

                current = current.right;
            }

            else {
                System.out.println("Duplicate: " + value);
                return;
            }
        }
    }

    // ---------------- INORDER ----------------
    // Left -> Root -> Right
    void inorder() {

        Stack<Node> stack = new Stack<>();
        Node current = root;

        while (current != null || !stack.isEmpty()) {

            // Go completely left
            while (current != null) {
                stack.push(current);
                current = current.left;
            }

            // Get node
            current = stack.pop();

            System.out.print(current.data + " ");

            // Go right
            current = current.right;
        }
    }

    // ---------------- PREORDER ----------------
    // Root -> Left -> Right
    void preorder() {

        if (root == null)
            return;

        Stack<Node> stack = new Stack<>();

        stack.push(root);

        while (!stack.isEmpty()) {

            Node current = stack.pop();

            System.out.print(current.data + " ");

            // Right first
            if (current.right != null)
                stack.push(current.right);

            // Left second
            if (current.left != null)
                stack.push(current.left);
        }
    }

    // ---------------- POSTORDER ----------------
    // Left -> Right -> Root
    void postorder() {

        if (root == null)
            return;

        Stack<Node> stack1 = new Stack<>();
        Stack<Node> stack2 = new Stack<>();

        stack1.push(root);

        while (!stack1.isEmpty()) {

            Node current = stack1.pop();

            stack2.push(current);

            if (current.left != null)
                stack1.push(current.left);

            if (current.right != null)
                stack1.push(current.right);
        }

        while (!stack2.isEmpty()) {

            Node current = stack2.pop();

            System.out.print(current.data + " ");
        }
    }

    // ---------------- LEVEL ORDER ----------------
    // Level by level
    void levelorder() {

        if (root == null)
            return;

        Queue<Node> queue = new LinkedList<>();

        queue.add(root);

        while (!queue.isEmpty()) {

            Node current = queue.remove();

            System.out.print(current.data + " ");

            if (current.left != null)
                queue.add(current.left);

            if (current.right != null)
                queue.add(current.right);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BST4 b = new BST4();

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        System.out.println("Enter elements:");

        for (int i = 1; i <= n; i++) {

            int value = sc.nextInt();

            b.insert(value);
        }

        System.out.println("\nInorder:");
        b.inorder();

        System.out.println("\nPreorder:");
        b.preorder();

        System.out.println("\nPostorder:");
        b.postorder();

        System.out.println("\nLevelorder:");
        b.levelorder();

        sc.close();
    }
}