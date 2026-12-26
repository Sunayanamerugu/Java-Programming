import java.util.*;
public class LinearSearch {
    static int linearSearch(int[] a, int key) {
        for(int i = 0; i < a.length; i++)
            if(a[i] == key) return i;
        return -1;
    }
    static int recursiveSearch(int[] a, int key, int index) {
        if(index == a.length) return -1;
        if(a[index] == key) return index;
        return recursiveSearch(a, key, index + 1);
    }
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)) {  
            System.out.print("Enter number of elements: ");
            int n = sc.nextInt();
            if(n <= 0) {
                System.out.println("Array is empty!");
                return;
            }
            int[] a = new int[n];
            System.out.println("Enter elements:");
            for(int i = 0; i < n; i++)
                a[i] = sc.nextInt();
            System.out.print("Enter element to search: ");
            int key = sc.nextInt();
            int res1 = linearSearch(a, key);
            int res2 = recursiveSearch(a, key, 0);
            System.out.println(res1 != -1 ? "Iterative: Found at " + res1 : "Iterative: Not Found");
            System.out.println(res2 != -1 ? "Recursive: Found at " + res2 : "Recursive: Not Found");
        }
    }
}
