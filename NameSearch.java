import java.util.*;
public class NameSearch {
    static void bubbleSort(String[] a) {
        for(int i = 0; i < a.length - 1; i++) {
            for(int j = 0; j < a.length - 1 - i; j++) {
                if(a[j].compareToIgnoreCase(a[j + 1]) > 0) {
                    String temp = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = temp;
                }
            }
        }
    }
    static int binarySearch(String[] a, String key) {
        int low = 0, high = a.length - 1;
        while(low <= high) {
            int mid = low + (high - low) / 2;
            int cmp = a[mid].compareToIgnoreCase(key);
            if(cmp == 0) return mid;
            else if(cmp < 0) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of names: ");
        int n = sc.nextInt();
        String[] a = new String[n];
        System.out.println("Enter names:");
        for(int i = 0; i < n; i++) {
            a[i] = sc.next();
        }
        bubbleSort(a);
        System.out.println("Sorted names:");
        for(String name : a) {
            System.out.print(name + " ");
        }
        System.out.println();
        System.out.print("Enter name to search: ");
        String key = sc.next();
        int result = binarySearch(a, key);
        if(result != -1)
            System.out.println("Found " + key + " at index " + result);
        else
            System.out.println("Name not found");
        sc.close();
    }
}
