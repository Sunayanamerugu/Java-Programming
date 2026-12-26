import java.util.*;
public class BubbleBinary {
    static void bubbleSort(int a[], int n) {
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n-i-1; j++) {
                if(a[j] > a[j + 1]) {
                    int temp = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = temp;
                }
            }
        }
    }
    static int binarySearch(int a[],int n, int key) {
        int low = 0, high = n - 1;
        while(low <= high) {
            int mid = (low + high) / 2;
            if(a[mid] == key) return mid;
            else if(a[mid] < key) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of elements:");
        int n = sc.nextInt();
        int a[] = new int[n];
        System.out.println("Enter elements:");
        for(int i = 0; i < n; i++)
            a[i] = sc.nextInt();
        bubbleSort(a,n);
        System.out.println("Sorted array:");
        for(int i =0; i<n;i++){
            System.out.print(a[i]+" ");
        }
        System.out.println("\nEnter element(key) to search:");
        int key = sc.nextInt();
        int res = binarySearch(a,n,key);
        if(res != -1)
            System.out.println("key Found at index " + res);
        else
            System.out.println("key Not Found");
        sc.close();
    }
}
