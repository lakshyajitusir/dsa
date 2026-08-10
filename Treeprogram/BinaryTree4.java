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


public class BinaryTree4 {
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
    static void preorder(Node root) {

    if (root == null)
        return;

    Stack s = new Stack();

    s.push(root);

    while (!s.isEmpty()) {

        Node temp = s.pop();

        System.out.print(temp.data + " ");

        if (temp.right != null)
            s.push(temp.right);

        if (temp.left != null)
            s.push(temp.left);
    }
         
}
    public static void main(String args[]) {

          System.out.println("Create Binary Tree");
        Node root = createTree();
        System.out.print("Pre Order : ");
        preOrder(root);
    }
}