class Stack {
    int top = -1;
    int arr[] = new int[5];
    void push(int value) {
        arr[++top] = value;
    }

    int pop() {
        return arr[top--];
    }
    boolean isEmpty() {
        return top == -1;
    }
}
public class StackDemo {
    public static void main(String[] args) {

        Stack s = new Stack();
        for (int i = 1; i <= 5; i++) {
            s.push(i);
        }
        System.out.println("Stack Elements:");

        while (!s.isEmpty()) {
            System.out.println(s.pop());
        }
    }
}