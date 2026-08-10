class Node {
    int data;
    Node left;
    Node right;

    Node(int data) {
        this.data = data;
    }
}

class BST1{
    Node root;

    Node insert(Node root, int value) {

        if (root == null) {
            return new Node(value);
        }

        if (value < root.data) {
            root.left = insert(root.left, value);
        }
        else if (value > root.data) {
            root.right = insert(root.right, value);
        }

        return root;
    }

    void inorder(Node root) {

        if (root != null) {
            inorder(root.left);
            System.out.print(root.data + " ");
            inorder(root.right);
        }
    }

    public static void main(String[] args) {

        BST1 b = new BST1();

        b.root = b.insert(b.root, 10);
        b.root = b.insert(b.root, 20);
        b.root = b.insert(b.root, 30);
        b.root = b.insert(b.root, 40);
        b.root = b.insert(b.root, 50);

        System.out.println("Inorder:");
        b.inorder(b.root);
    }
}