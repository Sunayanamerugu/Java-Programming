import java.util.*;
public class WordFrequency {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a text: ");
        String text = sc.nextLine();
        // Convert to lowercase and remove punctuation
        text = text.toLowerCase().replaceAll("[^a-zA-Z] ", "");
        String[] words = text.split("\\s+");
        HashMap<String, Integer> freq = new HashMap<>();

        // Count frequency
        for(String word: words){
            if(word.isEmpty()) continue;
            if(freq.containsKey(word)){
                freq.put(word, freq.get(word)+ 1);
            } else {
                freq.put(word, 1);
            }
        }
        // Display result
        System.out.println("Word Frequencies: ");
        for (Map.Entry<String, Integer> entry : freq.entrySet()){
            System.out.println(entry.getKey()+ ":" + entry.getValue());
        }
        sc.close();
    }
}
