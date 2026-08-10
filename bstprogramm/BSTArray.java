import java.util.Scanner;

class BSTArray{
    static int[] tree = new int[100];
    static int size = 0;

    // Insert into BST
    static void insert(int value) {
        int i = 0;

        while (true) {
            // Empty position
            if (tree[i] == 0) {
                tree[i] = value;
                size++;
                return;
            }

            // Go to left child
            if (value < tree[i]) {
                i = 2 * i + 1;
            }
            // Go to right child
            else if (value > tree[i]) {
                i = 2 * i + 2;
            }
            // Duplicate value
            else {
                System.out.println("Duplicate value: " + value);
                return;
            }
        }
    }

    // Display array
    static void display() {
        System.out.println("\nBST Array:");

        for (int i = 0; i < tree.length; i++) {
            if (tree[i] != 0) {
                System.out.println("Index " + i + " = " + tree[i]);
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        System.out.println("Enter elements:");

        for (int i = 0; i < n; i++) {
            int value = sc.nextInt();
            insert(value);
        }

        display();
    }
}