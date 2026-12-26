public class CmdSelection {
    public static void main(String[] args) {
        if(args.length == 0) {
            System.out.println("Please provide names as command-line arguments.");
            return;
        }
        String[] a = args;
        for(int i = 0; i < a.length - 1; i++) {
            int minIndex = i;
            for(int j = i + 1; j < a.length; j++) {
                if(a[j].compareToIgnoreCase(a[minIndex]) < 0) {
                    minIndex = j;
                }
            }
            if(minIndex != i) {
                String temp = a[minIndex];
                a[minIndex] = a[i];
                a[i] = temp;
            }
        }
        System.out.print("Sorted names: ");
        for(String name : a) {
            System.out.print(name + " ");
        }
        System.out.println();
    }
}
