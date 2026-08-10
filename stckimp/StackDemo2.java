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
 class StackDemo2{
    public static void main(String[] args) {

        Stack s = new Stack();
        int no=5;
        while(no>0) {
            s.push(no);
            no--;
        }
        System.out.println("Stack Elements:");
        int f=1;
        while (!s.isEmpty()) {
            f=f*s.pop();

        }
        System.out.println("fact="+f);
    }
}