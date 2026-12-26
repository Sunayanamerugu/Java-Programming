import java.util.Scanner;
class Node {
    int data;
    Node prev, next;
    Node(int val) {
        data = val;
        prev = null;
        next = null;
    }
}
class DoublyLinkedList {
    Node head;
    void insert(int val) {
        Node newNode = new Node(val);
        if (head == null) {
            head = newNode;
            return;
        }
        Node temp = head;
        while (temp.next != null)
            temp = temp.next;
        temp.next = newNode;
        newNode.prev = temp;
    }
    void display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }
    void searchDelete(int key) {
        Node temp = head;
        while (temp != null && temp.data != key)
            temp = temp.next;
        if (temp == null) {
            System.out.println("Element not found.");
            return;
        }
        if (temp == head) {         // Delete first node
            head = temp.next;
            if (head != null)
                head.prev = null;
        }
        else {
            temp.prev.next = temp.next;

            if (temp.next != null)
                temp.next.prev = temp.prev;
        }
        System.out.println("Element deleted successfully.");
    }
}
public class DoublyLinkedlistDemo {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        DoublyLinkedList list = new DoublyLinkedList();
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            list.insert(sc.nextInt());
        }
        System.out.println("\nDoubly Linked List:");
        list.display();
        System.out.print("\nEnter element to search and delete: ");
        int key = sc.nextInt();
        list.searchDelete(key);
        System.out.println("\nList after deletion:");
        list.display();
        sc.close();
    }
}