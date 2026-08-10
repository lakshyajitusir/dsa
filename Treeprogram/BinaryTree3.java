import java.util.*;
class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
    }
}


public class BinaryTree3 {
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
    /*
    // Display Node, Left and Right
    static void display(Node root) {

        if (root == null)
            return;

        System.out.print("Node : " + root.data);

        if (root.left != null)
            System.out.print("  Left : " + root.left.data);

        if (root.right != null)
            System.out.print("  Right : " + root.right.data);

        System.out.println();

        display(root.left);
        display(root.right);
    } 
    */

   /*
    static void preOrder(Node root) {
    if (root == null)
        return;

    System.out.print(root.data + " ");

    preOrder(root.left);
    preOrder(root.right);
}
*/
    /*
 static void inorder(Node root) {
    if (root == null)
        return;

    inorder(root.left);

    System.out.print(root.data + " ");

    inorder(root.right);
}
*/
    static void postorder(Node root) {
    if (root == null)
        return;

    postorder(root.left);

    postorder(root.right);

    System.out.print(root.data + " ");
}
    public static void main(String args[]) {

          System.out.println("Create Binary Tree");
        Node root = createTree();

      

        System.out.print("Level Order : ");
        postOrder(root);
    }
}