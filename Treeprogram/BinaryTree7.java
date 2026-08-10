import java.util.Scanner;

// Binary Tree Node
class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
        left = right = null;
    }
}

// Stack Node
class StackNode {
    Node data;
    StackNode next;

    StackNode(Node data) {
        this.data = data;
        next = null;
    }
}

// Stack using Linked List
class Stack {
    StackNode top = null;

    void push(Node x) {
        StackNode temp = new StackNode(x);
        temp.next = top;
        top = temp;
    }

    Node pop() {
        Node x = top.data;
        top = top.next;
        return x;
    }

    boolean isEmpty() {
        return top == null;
    }
}

public class BinaryTree7 {

    static Scanner sc = new Scanner(System.in);

    // Create Binary Tree
    static Node createTree() {

        System.out.print("Enter Node (-1 for NULL): ");
        int value = sc.nextInt();

        if (value == -1)
            return null;

        Node root = new Node(value);

        System.out.println("Left child of " + value);
        root.left = createTree();

        System.out.println("Right child of " + value);
        root.right = createTree();

        return root;
    }

    // Inorder Traversal without Recursion
    static void inOrder(Node root) {

        Stack s = new Stack();
        Node current = root;

        while (current != null || !s.isEmpty()) {

            while (current != null) {
                s.push(current);
                current = current.left;
            }

            current = s.pop();

            System.out.print(current.data + " ");

            current = current.right;
        }
    }

    public static void main(String args[]) {

        System.out.println("Create Binary Tree");

        Node root = createTree();

        System.out.print("\nInorder Traversal : ");
        inOrder(root);
    }
}