import java.util.StringTokenizer;
import java.util.Scanner;
public class IntegerTokenizer {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a line of integers:");
        String input = sc.nextLine();

        StringTokenizer st = new StringTokenizer(input);

        int sum = 0;
        System.out.println("Integers are:");
        // Process each token
        while (st.hasMoreTokens()) {
            String token = st.nextToken();
            int num = Integer.parseInt(token);

            System.out.println(num);
            sum += num;
        }
        System.out.println("Sum = " + sum);
        sc.close();
    }
}
