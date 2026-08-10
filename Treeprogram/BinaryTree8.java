import java.util.Scanner;

class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
        left = right = null;
    }
}

// Queue using Array
class Queue {
    Node arr[] = new Node[20];
    int front = 0, rear = -1;

    void enqueue(Node x) {
        arr[++rear] = x;
    }

    Node dequeue() {
        return arr[front++];
    }

    boolean isEmpty() {
        return front > rear;
    }
}

public class BinaryTree8 {

    static Scanner sc = new Scanner(System.in);

    // Create Tree Without Recursion
    static Node createTree() {

        System.out.print("Enter Root Node (-1 for NULL): ");
        int value = sc.nextInt();

        if (value == -1)
            return null;

        Node root = new Node(value);

        Queue q = new Queue();
        q.enqueue(root);

        while (!q.isEmpty()) {

            Node temp = q.dequeue();

            System.out.print("Left child of " + temp.data + " (-1 for NULL): ");
            int left = sc.nextInt();

            if (left != -1) {
                temp.left = new Node(left);
                q.enqueue(temp.left);
            }

            System.out.print("Right child of " + temp.data + " (-1 for NULL): ");
            int right = sc.nextInt();

            if (right != -1) {
                temp.right = new Node(right);
                q.enqueue(temp.right);
            }
        }

        return root;
    }

    // Preorder Traversal (Recursive)
    static void preOrder(Node root) {
        if (root == null)
            return;

        System.out.print(root.data + " ");
        preOrder(root.left);
        preOrder(root.right);
    }

    public static void main(String args[]) {

        Node root = createTree();

        System.out.print("\nPreorder : ");
        preOrder(root);
    }
}