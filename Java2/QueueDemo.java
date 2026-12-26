import java.util.Scanner;
class QueueOverflowException extends Exception{
    public QueueOverflowException(String msg){
        super(msg);
    }
}
class QueueUnderflowException extends Exception{
    public QueueUnderflowException(String msg){
        super(msg);
    }
}
class Queue {
    int[] queue;
    int front, rear, capacity;
    Queue(int size) {
        capacity = size; queue = new int[capacity];
        front = 0; rear = -1;
    }
    boolean isEmpty() {
        return rear < front;
    }
    boolean isFull() {
        return rear == capacity - 1;
    }
    int size() {
        if (isEmpty())
            return 0;
        return rear - front + 1;
    }
    void enqueue(int data) throws QueueOverflowException {
        if (isFull())
            throw new QueueOverflowException("Queue Overflow");
        queue[++rear] = data;
    }
    int dequeue() throws QueueUnderflowException {
        if (isEmpty())
            throw new QueueUnderflowException("Queue Underflow");
        return queue[front++];
    }
}
public class QueueDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Queue Size: ");
        int n = sc.nextInt();
        Queue q = new Queue(n);
        try {
            System.out.println("Enter " + n + " integers:");
            for (int i = 0; i < n; i++) {
                q.enqueue(sc.nextInt());
            }
            System.out.println("\nQueue Elements (FIFO Order):");
            while (!q.isEmpty()) {
                System.out.print(q.dequeue() + " ");
            }
        } catch (QueueOverflowException | QueueUnderflowException e) {
            System.out.println(e.getMessage());
        }
        sc.close();
    }
}
