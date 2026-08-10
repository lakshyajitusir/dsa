import java.util.*;
class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
    }
}

class Queue {
    Node arr[] = new Node[20];
    int front = 0;
    int rear = -1;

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

public class BinaryTree2 {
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

    static void levelOrder(Node root) {

        if (root == null)
            return;

        Queue q = new Queue();
        q.enqueue(root);

        while (!q.isEmpty()) {

            Node temp = q.dequeue();

            System.out.print(temp.data + " ");

            if (temp.left != null)
                q.enqueue(temp.left);

            if (temp.right != null)
                q.enqueue(temp.right);
        }
    }

    public static void main(String args[]) {

          System.out.println("Create Binary Tree");
        Node root = createTree();

      

        System.out.print("Level Order : ");
        levelOrder(root);
    }
}