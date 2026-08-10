class Stack {
    char arr[] = new char[100];
    int top = -1;

    void push(char ch) {
        arr[++top] = ch;
    }

    char pop() {
        if (top == -1)
            return '\0';
        return arr[top--];
    }

    boolean isEmpty() {
        return top == -1;
    }
}
class ParenthesesEvaluation {

    static boolean isBalanced(String exp) {

        Stack s = new Stack();

        for (int i = 0; i < exp.length(); i++) {

            char ch = exp.charAt(i);

            // Opening brackets
            if (ch == '(' || ch == '{' || ch == '[') {
                s.push(ch);
            }

            // Closing brackets
            else if (ch == ')' || ch == '}' || ch == ']') {

                if (s.isEmpty())
                    return false;

                char x = s.pop();

                if ((ch == ')' && x != '(') ||
                    (ch == '}' && x != '{') ||
                    (ch == ']' && x != '[')) {
                    return false;
                }
            }
        }

        return s.isEmpty();
    }

    public static void main(String[] args) {

        String exp = "{(A+B)*[C-D]}";

        if (isBalanced(exp))
            System.out.println("Balanced Parentheses");
        else
            System.out.println("Not Balanced");
    }
}