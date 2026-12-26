import java.io.*;
import java.util.*;
public class File3 {
    public static void main(String args[]){
        if(args.length !=2){
            System.out.println("Usage: java File3 <inputfile> <outputfile> ");
            return;
        }   
        String inputFile = args[0];
        String outputFile = args[1];
        ArrayList<String> names = new ArrayList<>();
        try{
            BufferedReader br = new BufferedReader(new FileReader(inputFile));
            String line;
            while((line = br.readLine()) != null) {
                names.add(line.trim());
            }
            br.close();
            Collections.sort(names); //sort names
            //Write Sorted names to output file
            BufferedWriter bw = new BufferedWriter(new FileWriter(outputFile));
            for(String name : names){
                bw.write(name);
                bw.newLine();
            }
            bw.close();
            System.out.println("Names sorted and written Succesfully!");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
