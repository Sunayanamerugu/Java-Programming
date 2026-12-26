import java.util.*;
public class InsertionBinary {
    static void insertionSort(char[] a, int n) {
        for(int i = 1; i < n; i++) {
            char key = a[i];
            int j = i - 1;
            while(j >= 0 && a[j] > key) {
                a[j + 1] = a[j];
                j--;
            }
            a[j + 1] = key;
        }
    }
    static int binarySearch(char[] a, int low, int high, char key) {
        if(low > high) return -1; //not found
        int mid = low + (high - low) / 2; // safer
        if(a[mid] == key)
            return mid;
        else if(a[mid] < key)
            return binarySearch(a, mid + 1, high, key); //Search right half
        else
            return binarySearch(a, low, mid - 1, key);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of characters: ");
        int n = sc.nextInt();
        char[] a = new char[n];
        System.out.print("Enter characters: ");
        for(int i = 0; i < n; i++) {
            a[i] = sc.next().charAt(0);
        }
        insertionSort(a,n);
        System.out.print("Sorted array: ");
        for(char c : a) {                   //utility to print array
            System.out.print(c + " ");
        }
       
        System.out.println("\nEnter character to search: ");
        char key = sc.next().charAt(0);
        int res = binarySearch(a, 0, n - 1, key);
        if(res != -1)
            System.out.println("Found '" + key + "' at index " + res);
        else
            System.out.println("Character not found");
        sc.close();
    }
}
