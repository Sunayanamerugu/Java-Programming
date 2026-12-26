import java.util.*;

public class LinkedBinary {
    public static void main(String args[]) {

        LinkedList<String> list = new LinkedList<>();

        list.add("red");
        list.add("blue");
        list.add("green");
        list.add("yellow");
        list.add("black");

        Collections.sort(list);

        String key = "green";

        int pos = Collections.binarySearch(list,key);

        if(pos >= 0)
            System.out.println("Color Found");
        else
            System.out.println("Color Not Found");
    }
}
