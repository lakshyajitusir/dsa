import java.util.*;
class Stack {
    Node arr[] = new Node[20];
    int top = -1;

    void push(Node x) {
        arr[++top] = x;
    }

    Node pop() {
        return arr[top--];
    }

    boolean isEmpty() {
        return top == -1;
    }
}
class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
    }
}


public class BinaryTree5 {
     static Scanner sc = new Scanner(System.in);

    // Create Tree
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
    static void inOrder(Node root) {

    Stack s = new Stack();

    Node current = root;

    while (current != null || !s.isEmpty()) {

        // Push all left nodes
        while (current != null) {
            s.push(current);
            current = current.left;
        }

        // Pop and print
        current = s.pop();
        System.out.print(current.data + " ");

        // Visit right subtree
        current = current.right;
    }
         
}
    public static void main(String args[]) {

          System.out.println("Create Binary Tree");
        Node root = createTree();
        System.out.print("in Order : ");
        inOrder(root);
    }
}