import java.util.Scanner;
class Node {                    // Node class
    int data;
    Node next;
    Node(int data) {
        this.data = data;
        this.next = null;
    }
}
class SinglyLinkedList {        // Singly Linked List class
    Node head;
    void insert(int data) {      // Insert at end
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node temp = head;
        while (temp.next != null)
            temp = temp.next;
        temp.next = newNode;
    }
    void display() {             // Display the list
        if (head == null) {
            System.out.println("List is Empty");
            return;
        }
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }
    void searchDelete(int key) {         // Search and Delete
        Node temp = head, prev = null;
        while (temp != null && temp.data != key) {
            prev = temp;
            temp = temp.next;
        }
        if (temp == null) {
            System.out.println("Element not found.");
            return;
        }
        if (prev == null)
            head = head.next;      // Delete first node
        else
            prev.next = temp.next; // Delete middle/last node
        System.out.println("Element deleted successfully.");
    }
}
public class SinglyLinkedlistDemo  {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SinglyLinkedList list = new SinglyLinkedList();
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            list.insert(sc.nextInt());
        }
        System.out.println("\nLinked List:");
        list.display();
        System.out.print("\nEnter element to search and delete: ");
        int key = sc.nextInt();
        list.searchDelete(key);
        System.out.println("\nLinked List after deletion:");
        list.display();
        sc.close();
    }
}
