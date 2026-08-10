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

    Node peek() {
        return arr[top];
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

public class BinaryTreePostOrder6 {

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

    // Postorder without recursion using one stack
    static void postOrder(Node root) {

        Stack s = new Stack();
        Node current = root;
        Node lastVisited = null;

        while (current != null || !s.isEmpty()) {

            if (current != null) {
                s.push(current);
                current = current.left;
            } else {

                Node temp = s.peek();

                if (temp.right != null && lastVisited != temp.right) {
                    current = temp.right;
                } else {
                    System.out.print(temp.data + " ");
                    lastVisited = s.pop();
                }
            }
        }
    }

    public static void main(String args[]) {

        System.out.println("Create Binary Tree");

        Node root = createTree();

        System.out.print("Post Order : ");
        postOrder(root);
    }
}