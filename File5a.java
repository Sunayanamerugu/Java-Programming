//a) Program to count lines, words, and characters in a file
import java.io.*;
public class File5a {
    public static void main(String args[]){
        if(args.length != 1){
            System.out.println("Usage: java File5a <filename>");
            return;
        }
        String filename = args[0];
        int lines = 0, words = 0, characters = 0;
        try{
            BufferedReader br = new BufferedReader(new FileReader(filename));
            String line;
            while ((line = br.readLine())!= null){
                lines++;
                characters += line.length();

                //split words
                String w[] = line.trim().split("\\s+"); 
                if(line.trim().length() !=0){
                    words += w.length;
                } 
            }
            br.close();
            System.out.println("Lines: " + lines);
            System.out.println("Words: " + words);
            System.out.println("Characters: " + characters);
        } catch (FileNotFoundException e){
            System.out.println("File not found!");
        } catch (IOException e){
            System.out.println("Error reading file!");
        }
    }
}
