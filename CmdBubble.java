public class CmdBubble {
    public static void main(String[] args) {
        // Check if no arguments are passed
        if(args.length == 0) {
            System.out.println("Please provide integers as command-line arguments.");
            return;
        }
        int n = args.length;
        int[] a = new int[n];
        // Convert arguments to integers safely
        try {
            for(int i = 0; i < n; i++) {
                a[i] = Integer.parseInt(args[i]);
            }
        } catch(NumberFormatException e) {
            System.out.println("Invalid input! Please enter only integers.");
            return;
        }
        // Bubble Sort with optimization
        for(int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for(int j = 0; j < n - 1 - i; j++) {
                if(a[j] > a[j + 1]) {
                    int temp = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = temp;
                    swapped = true;
                }
            }
            // Stop early if already sorted
            if(!swapped) break;
        }
        System.out.print("Sorted elements: ");
        for(int x : a) {
            System.out.print(x + " ");
        }
        System.out.println();
    }
}
