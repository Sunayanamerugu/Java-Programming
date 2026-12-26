import java.io.*;
public class File6 {
    public static void main(String args[]){
        if(args.length!=2){
            System.out.println("Usage: java File6 <srcfile> <destfile> ");
            return;
        }
        String source = args[0];
        String destination = args[1];
        try{
            FileInputStream fin = new FileInputStream(source);
            FileOutputStream fout = new FileOutputStream(destination);
            int ch;
            while((ch = fin.read()) != -1){
                fout.write(ch);
            }
            fin.close();
            fout.close();
            System.out.println("File copied Succesfully!");
        } catch (FileNotFoundException e) {
            System.out.println("File not found!");
        } catch (IOException e) {
            System.out.println("Error during file operation!");
        }
    }
}
