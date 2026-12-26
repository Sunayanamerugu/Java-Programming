import java.util.*;
public class SelectionBinary {
    static void selectionSort(int[] a) {
        int n= a.length;
        for(int i = 0; i < n - 1; i++) {
            int min = i;
            for(int j = i + 1; j < n; j++) {
                if(a[j] < a[min]) {
                    min = j;
                }
            }
            if(min != i) {
                int temp = a[i];
                a[i] = a[min];
                a[min] = temp;
            }
        }
    }
    static int binarySearch(int[] a, int key) {
        int low = 0, high = a.length - 1;
        while(low <= high) {
            int mid = low + (high - low) / 2; 
            if(a[mid] == key)
                return mid;
            else if(a[mid] < key)
                low = mid + 1;
            else
                high = mid - 1;
        }
        return -1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.println("Enter elements:");
        for(int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        selectionSort(a);
        System.out.print("Sorted array: ");
        for(int num : a) {
            System.out.print(num + " ");
        }
        System.out.print("\nEnter element to search: ");
        int key = sc.nextInt();
        int result = binarySearch(a, key);
        if(result != -1)
            System.out.println("Found at index " + result);
        else
            System.out.println("Not Found");
        sc.close();
    }
}
