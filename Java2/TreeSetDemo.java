import java.util.*;

public class TreeSetDemo {
    public static void main(String args[]) {

        TreeSet<String> set = new TreeSet<>();

        set.add("red");
        set.add("blue");
        set.add("green");
        set.add("yellow");
        set.add("black");

        Iterator<String> it = set.iterator();

        while(it.hasNext())
            System.out.println(it.next());
    }
}
