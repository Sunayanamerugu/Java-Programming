import java.util.*;

public class ReverseLinkedList {
    public static void main(String args[]) {

        LinkedList<String> list = new LinkedList<>();

        list.add("red");
        list.add("blue");
        list.add("green");
        list.add("yellow");
        list.add("black");

        ListIterator<String> it = list.listIterator(list.size());

        while(it.hasPrevious()) {
            String s = it.previous();

            if(s.length() < 5)
                it.remove();
        }

        System.out.println(list);
    }
}