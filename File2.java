import java.io.*;
public class File2 {
    public static void main(String args[]){
        if(args.length !=3) {
            System.out.println("Usage: java File2 <filename> <position> <character>");
            return;
        }
        String filename = args[0];
        int position = Integer.parseInt(args[1]); //byte position
        char newChar = args[2].charAt(0);
        try{
            RandomAccessFile file = new RandomAccessFile(filename, "rw");
            if(position < 0 || position >= file.length()){  //To check if the position is valid 
                System.out.println("Invalid position!");
                file.close();
                return;
            }
            file.seek(position);     //Move pointer to given position
            file.writeByte(newChar);  // Write new Character
            System.out.println("Character replaced successfully!");
            file.close();
        } catch (Exception e){
            System.out.println("Error: " + e.getMessage());
        }
    }
    
}
