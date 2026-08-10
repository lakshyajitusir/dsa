class Stack<T> {
    private int top;
    private Object arr[];
    private int size;

    Stack(int size) {
        this.size = size;
        arr = new Object[size];
        top = -1;
    }

    // Push
    void push(T value) {
        if (top == size - 1) {
            System.out.println("Stack Overflow");
            return;
        }
        arr[++top] = value;
    }
    // Pop
    @SuppressWarnings("unchecked")
    T pop() {
        if (top == -1) {
            System.out.println("Stack Underflow");
            return null;
        }
        return (T) arr[top--];
    }

    // Peek
    @SuppressWarnings("unchecked")
    T peek() {
        if (top == -1) {
            return null;
        }
        return (T) arr[top];
    }

    // Check Empty
    boolean isEmpty() {
        return top == -1;
    }

    // Display
    void display() {
        if (isEmpty()) {
            System.out.println("Stack is Empty");
            return;
        }
        System.out.println("Stack Elements:");
        for (int i = top; i >= 0; i--) {
            System.out.println(arr[i]);
        }
    }
}

public class StackDemo1{
    public static void main(String[] args) {

        Stack<Integer> s = new Stack<>(5);

        for (int i = 1; i <= 5; i++) {
            s.push(i);
        }

        s.display();

        System.out.println("\nAfter Pop:");
        while (!s.isEmpty()) {
            System.out.println(s.pop());
        }

        Stack<String> s1= new Stack<>(5);

        s1.push("Java");
        s1.push("Python");
        s1.push("C");
        s1.push("C++");
        s1.push("PHP");

        System.out.println("Stack Elements:");

        while (!s1.isEmpty()) {
            System.out.println(s1.pop());
        }
    }
}