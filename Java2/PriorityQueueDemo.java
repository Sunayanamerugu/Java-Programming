import java.util.*;

public class PriorityQueueDemo {
    public static void main(String args[]) {

        PriorityQueue<String> pq = new PriorityQueue<>();

        pq.add("red");
        pq.add("blue");
        pq.add("green");
        pq.add("yellow");
        pq.add("black");

        System.out.println("Traversal");

        Iterator<String> it = pq.iterator();

        while(it.hasNext())
            System.out.println(it.next());

        System.out.println("Removing");

        while(!pq.isEmpty())
            System.out.println(pq.poll());
    }
}