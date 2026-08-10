import java.util.Scanner;

class Node {

    int data;
    Node left;
    Node right;

    Node(int data) {
        this.data = data;
    }
}

class BSTBig {

    Node root;

    // INSERT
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


    // DISPLAY - INORDER
    void display(Node root) {

        if (root == null) {
            return;
        }

        display(root.left);

        System.out.print(root.data + " ");

        display(root.right);
    }


    // FIND BIGGEST ELEMENT
    int biggest() {

        if (root == null) {
            System.out.println("Tree is empty");
            return -1;
        }

        Node current = root;

        while (current.right != null) {

            current = current.right;
        }

        return current.data;
    }


    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BSTBig b = new BSTBig();

        System.out.print("Enter number of elements: ");

        int n = sc.nextInt();

        System.out.println("Enter elements:");

        for (int i = 1; i <= n; i++) {

            int value = sc.nextInt();

            b.insert(value);
        }


        System.out.println("\nBST elements:");

        b.display(b.root);


        System.out.println("\n\nBiggest element:");

        System.out.println(b.biggest());

        sc.close();
    }
}