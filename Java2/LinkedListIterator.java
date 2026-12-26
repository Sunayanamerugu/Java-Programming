import java.util.*;

public class LinkedListIterator{
    public static void main(String args[]) {
        LinkedList<String> list = new LinkedList<>();

        list.add("red");
        list.add("blue");
        list.add("green");
        list.add("yellow");
        list.add("black");

        Iterator<String> it = list.iterator();

        while(it.hasNext()) {
            String s = it.next();
            if(s.length() < 5)
                it.remove();
        }

        System.out.println(list);
    }
}
