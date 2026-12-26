import java.io.*;
import java.util.*;
public class File4 {
    public static void main(String args[]){
        if(args.length !=2){
            System.out.println("Usage: java File4 <inputFile> <outputFile> ");
            return;
        }
        String inputFile = args[0];
        String outputFile = args[1];
        ArrayList<Integer> numbers = new ArrayList<>();
        try{
            BufferedReader br = new BufferedReader(new FileReader(inputFile));
            String line;
            while ((line = br.readLine()) !=null){
                //split if multiple numbers in one line
                String parts[] = line.trim().split("\\s+");
                for(String p: parts){
                    if(!p.isEmpty()) {
                        numbers.add(Integer.parseInt(p));
                    }
                }
            }
            br.close();
            Collections.sort(numbers);
            BufferedWriter bw = new BufferedWriter(new FileWriter(outputFile));
            for(int num : numbers){
                bw.write(num + " ");
            }
            bw.close();
            System.out.println("Numbers sorted and written successfully!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }   
}
