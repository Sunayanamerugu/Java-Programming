//b) Program to check whether file is ordinary file or directory
import java.io.*;
public class File5b {
    public static void main(String args[]){
        if(args.length != 1){
            System.out.println("Usage: java File5b <filename>");
            return;
        }
        File f = new File(args[0]);
        if(!f.exists()) {
            System.out.println("File does not exist!");
        } else if (f.isFile()){
            System.out.println("It is an ordinary file.");
        } else if (f.isDirectory()){
            System.out.println("It is a directory.");
        }
    }
}
