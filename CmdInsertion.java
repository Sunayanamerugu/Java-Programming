public class CmdInsertion {
    public static void main(String[] args) {
        if(args.length == 0) {
            System.out.println("Please provide characters as command-line arguments.");
            return;
        }
        char[] a = new char[args.length];
        // Convert arguments to characters safely
        for(int i = 0; i < args.length; i++) {
            if(args[i].isEmpty()) {
                System.out.println("Invalid input! Empty argument found.");
                return;
            }
            a[i] = Character.toLowerCase(args[i].charAt(0)); // case-insensitive
        }
        // Insertion Sort
        for(int i = 1; i < a.length; i++) {
            char key = a[i];
            int j = i - 1;

            while(j >= 0 && a[j] > key) {
                a[j + 1] = a[j];
                j--;
            }
            a[j + 1] = key;
        }
        System.out.print("Sorted characters: ");
        for(char c : a) {
            System.out.print(c + " ");
        }
        System.out.println();
    }
}
