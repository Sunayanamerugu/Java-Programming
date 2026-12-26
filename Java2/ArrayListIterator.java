import java.util.*;

public class ArrayListIterator {
    public static void main(String args[]) {

        ArrayList<String> list = new ArrayList<>();

        list.add("red");
        list.add("blue");
        list.add("green");
        list.add("yellow");
        list.add("black");

        System.out.println("Using foreach:");

        for(String s : list)
            System.out.println(s);

        ListIterator<String> it = list.listIterator();

        while(it.hasNext()) {
            if(it.next().equals("yellow"))
                it.set("purple");
        }

        System.out.println(list);
    }
}
