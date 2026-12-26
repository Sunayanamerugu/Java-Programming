import java.util.Arrays;
import java.util.Scanner;
public class AnagramCheck {
    public static boolean isAnagram(String s1, String s2) {
        s1 = s1.toLowerCase();
        s2 = s2.toLowerCase();
        if (s1.length() != s2.length()) {
            return false;
        }
        char[] arr1 = s1.toCharArray();
        char[] arr2 = s2.toCharArray();

        Arrays.sort(arr1);
        Arrays.sort(arr2);
        return Arrays.equals(arr1, arr2);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first word: ");
        String word1 = sc.nextLine();
        System.out.print("Enter second word: ");
        String word2 = sc.nextLine();

        if (isAnagram(word1, word2)) {
            System.out.println("The words are anagrams.");
        } else {
            System.out.println("The words are NOT anagrams.");
        }
        sc.close();
    }
}
