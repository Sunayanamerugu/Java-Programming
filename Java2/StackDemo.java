import java.util.Scanner;
// Custom Exception for Stack Overflow
class StackOverflowException extends Exception {
    public StackOverflowException(String msg) {
        super(msg);
    }
}
// Custom Exception for Stack Underflow
class StackUnderflowException extends Exception {
    public StackUnderflowException(String msg) {
        super(msg);
    }
}
class Stack {
    int[] stack;
    int top, capacity;
    Stack(int size) {
        capacity = size;
        stack = new int[capacity];
        top = -1;
    }
    boolean isEmpty() {
        return top == -1;
    }
    boolean isFull() {
        return top == capacity - 1;
    }
    int size() {
        return top + 1;
    }
    void push(int data) throws StackOverflowException {
        if (isFull())
            throw new StackOverflowException("Stack Overflow");
        stack[++top] = data;
    }
    int pop() throws StackUnderflowException {
        if (isEmpty())
            throw new StackUnderflowException("Stack Underflow");
        return stack[top--];
    }
}
public class StackDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Stack Size: ");
        int n = sc.nextInt();
        Stack s = new Stack(n);
        try {
            System.out.println("Enter " + n + " integers:");
            for (int i = 0; i < n; i++) {
                s.push(sc.nextInt());
            }
            System.out.println("\nElements in Reverse Order:");
            while (!s.isEmpty()) {
                System.out.print(s.pop() + " ");
            }
        } catch (StackOverflowException | StackUnderflowException e) {
            System.out.println(e.getMessage());
        }
        sc.close();
    }
} 
