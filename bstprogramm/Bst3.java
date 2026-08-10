import java.util.Scanner;

class Node {
    int data;
    Node left;
    Node right;

    Node(int data) {
        this.data = data;
    }
}

class BST3 {

    Node root;

    // Insert without recursion
    void insert(int value) {

        Node newNode = new Node(value);

        // If tree is empty
        if (root == null) {
            root = newNode;
            return;
        }

        Node current = root;

        while (true) {

            // Go to left
            if (value < current.data) {

                if (current.left == null) {
                    current.left = newNode;
                    return;
                }

                current = current.left;
            }

            // Go to right
            else if (value > current.data) {

                if (current.right == null) {
                    current.right = newNode;
                    return;
                }

                current = current.right;
            }

            // Duplicate
            else {
                System.out.println("Duplicate value: " + value);
                return;
            }
        }
    }

    // Inorder traversal
    void inorder(Node root) {

        if (root != null) {
            inorder(root.left);
            System.out.print(root.data + " ");
            inorder(root.right);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BST3 b = new BST3();

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        System.out.println("Enter elements:");

        for (int i = 1; i <= n; i++) {

            int value = sc.nextInt();

            b.insert(value);
        }

        System.out.println("Inorder:");
        b.inorder(b.root);

        sc.close();
    }
}