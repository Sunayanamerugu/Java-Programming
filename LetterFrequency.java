public class LetterFrequency {
    public static void main(String args[]){
    if(args.length==0){
        System.out.println("Please provide a string as command line arguement.");
        return;
    }    
    String text = args[0].toLowerCase();
    int[] freq = new int[26]; 
    for(int i=0; i<text.length(); i++){
        char ch = text.charAt(i);
        if(ch>='a' && ch <='z'){
            freq[ch - 'a']++;
        }
    }
    System.out.println("Letter Frequencies: ");
    for(int i=0; i< 26; i++){
        if(freq[i]>0){
            char letter = (char)(i+'a');
            System.out.println(letter + " : " + freq[i]);
        }
    }
    }
}
