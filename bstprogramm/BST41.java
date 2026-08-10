import java.util.Scanner;
import java.util.Stack;
import java.util.Queue;
import java.util.LinkedList;

class Node<T extends Comparable<T>> {

    T data;
    Node<T> left;
    Node<T> right;

    Node(T data) {
        this.data = data;
    }
}

class BST41<T extends Comparable<T>> {

    Node<T> root;

    // INSERT - without recursion
    void insert(T value) {

        Node<T> newNode = new Node<>(value);

        if (root == null) {
            root = newNode;
            return;
        }

        Node<T> current = root;

        while (true) {

            // value < current.data
            if (value.compareTo(current.data) < 0) {

                if (current.left == null) {
                    current.left = newNode;
                    return;
                }

                current = current.left;
            }

            // value > current.data
            else if (value.compareTo(current.data) > 0) {

                if (current.right == null) {
                    current.right = newNode;
                    return;
                }

                current = current.right;
            }

            // value == current.data
            else {
                System.out.println("Duplicate: " + value);
                return;
            }
        }
    }

    // INORDER
    // Left -> Root -> Right
    void inorder() {

        Stack<Node<T>> stack = new Stack<>();

        Node<T> current = root;

        while (current != null || !stack.isEmpty()) {

            while (current != null) {

                stack.push(current);

                current = current.left;
            }

            current = stack.pop();

            System.out.print(current.data + " ");

            current = current.right;
        }
    }

    // PREORDER
    // Root -> Left -> Right
    void preorder() {

        if (root == null)
            return;

        Stack<Node<T>> stack = new Stack<>();

        stack.push(root);

        while (!stack.isEmpty()) {

            Node<T> current = stack.pop();

            System.out.print(current.data + " ");

            // Right first
            if (current.right != null)
                stack.push(current.right);

            // Left second
            if (current.left != null)
                stack.push(current.left);
        }
    }

    // POSTORDER
    // Left -> Right -> Root
    void postorder() {

        if (root == null)
            return;

        Stack<Node<T>> stack1 = new Stack<>();
        Stack<Node<T>> stack2 = new Stack<>();

        stack1.push(root);

        while (!stack1.isEmpty()) {

            Node<T> current = stack1.pop();

            stack2.push(current);

            if (current.left != null)
                stack1.push(current.left);

            if (current.right != null)
                stack1.push(current.right);
        }

        while (!stack2.isEmpty()) {

            Node<T> current = stack2.pop();

            System.out.print(current.data + " ");
        }
    }

    // LEVEL ORDER
    void levelorder() {

        if (root == null)
            return;

        Queue<Node<T>> queue = new LinkedList<>();

        queue.add(root);

        while (!queue.isEmpty()) {

            Node<T> current = queue.remove();

            System.out.print(current.data + " ");

            if (current.left != null)
                queue.add(current.left);

            if (current.right != null)
                queue.add(current.right);
        }
    }

    public static void main(String[] args) {

        // Integer BST
        BST41<Integer> b = new BST41<>();

        Scanner sc = new Scanner(System.in);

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