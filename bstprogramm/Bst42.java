import java.util.Scanner;


// ================= BST NODE =================

class Node {

    int data;
    Node left;
    Node right;

    Node(int data) {
        this.data = data;
    }
}


// ================= LINKED LIST NODE =================

class ListNode {

    Node data;
    ListNode next;

    ListNode(Node data) {
        this.data = data;
    }
}


// ================= USER DEFINED LINKED LIST =================

class MyLinkedList {

    ListNode head;
    int size;

    // Add at beginning
    void addFirst(Node data) {

        ListNode newNode = new ListNode(data);

        newNode.next = head;
        head = newNode;

        size++;
    }

    // Remove from beginning
    Node removeFirst() {

        if (head == null) {
            return null;
        }

        Node data = head.data;

        head = head.next;

        size--;

        return data;
    }

    boolean isEmpty() {

        return head == null;
    }
}


// ================= USER DEFINED STACK =================

class MyStack {

    MyLinkedList list = new MyLinkedList();

    void push(Node data) {

        list.addFirst(data);
    }

    Node pop() {

        return list.removeFirst();
    }

    boolean isEmpty() {

        return list.isEmpty();
    }
}


// ================= USER DEFINED QUEUE =================

class MyQueue {

    ListNode front;
    ListNode rear;

    // Add at rear
    void enqueue(Node data) {

        ListNode newNode = new ListNode(data);

        if (rear == null) {

            front = newNode;
            rear = newNode;

        }
        else {

            rear.next = newNode;
            rear = newNode;
        }
    }

    // Remove from front
    Node dequeue() {

        if (front == null) {
            return null;
        }

        Node data = front.data;

        front = front.next;

        if (front == null) {
            rear = null;
        }

        return data;
    }

    boolean isEmpty() {

        return front == null;
    }
}


// ================= BST =================

class Bst42{

    Node root;


    // ================= INSERT =================

    // Insert without recursion

    void insert(int value) {

        Node newNode = new Node(value);

        if (root == null) {

            root = newNode;
            return;
        }

        Node current = root;

        while (true) {

            // LEFT
            if (value < current.data) {

                if (current.left == null) {

                    current.left = newNode;
                    return;
                }

                current = current.left;
            }


            // RIGHT
            else if (value > current.data) {

                if (current.right == null) {

                    current.right = newNode;
                    return;
                }

                current = current.right;
            }


            // DUPLICATE
            else {

                System.out.println("Duplicate: " + value);
                return;
            }
        }
    }


    // ================= INORDER =================

    // Left -> Root -> Right

    void inorder() {

        MyStack stack = new MyStack();

        Node current = root;

        while (current != null || !stack.isEmpty()) {


            // Go left

            while (current != null) {

                stack.push(current);

                current = current.left;
            }


            // Pop

            current = stack.pop();

            System.out.print(current.data + " ");


            // Go right

            current = current.right;
        }
    }


    // ================= PREORDER =================

    // Root -> Left -> Right

    void preorder() {

        if (root == null) {
            return;
        }

        MyStack stack = new MyStack();

        stack.push(root);

        while (!stack.isEmpty()) {

            Node current = stack.pop();

            System.out.print(current.data + " ");


            // Right first

            if (current.right != null) {

                stack.push(current.right);
            }


            // Left second

            if (current.left != null) {

                stack.push(current.left);
            }
        }
    }


    // ================= POSTORDER =================

    // Left -> Right -> Root

    void postorder() {

        if (root == null) {
            return;
        }


        MyStack stack1 = new MyStack();

        MyStack stack2 = new MyStack();


        stack1.push(root);


        while (!stack1.isEmpty()) {

            Node current = stack1.pop();

            stack2.push(current);


            if (current.left != null) {

                stack1.push(current.left);
            }


            if (current.right != null) {

                stack1.push(current.right);
            }
        }


        while (!stack2.isEmpty()) {

            Node current = stack2.pop();

            System.out.print(current.data + " ");
        }
    }


    // ================= LEVEL ORDER =================

    // Level by level

    void levelorder() {

        if (root == null) {
            return;
        }


        MyQueue queue = new MyQueue();

        queue.enqueue(root);


        while (!queue.isEmpty()) {

            Node current = queue.dequeue();

            System.out.print(current.data + " ");


            if (current.left != null) {

                queue.enqueue(current.left);
            }


            if (current.right != null) {

                queue.enqueue(current.right);
            }
        }
    }


    // ================= MAIN =================

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Bst42 b = new Bst42();


        System.out.print("Enter number of elements: ");

        int n = sc.nextInt();


        System.out.println("Enter elements:");

        for (int i = 1; i <= n; i++) {

            int value = sc.nextInt();

            b.insert(value);
        }


        System.out.println("\nInorder:");

        b.inorder();


        System.out.println("\nPreorder:");

        b.preorder();


        System.out.println("\nPostorder:");

        b.postorder();


        System.out.println("\nLevelorder:");

        b.levelorder();


        sc.close();
    }
}