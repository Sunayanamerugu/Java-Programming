import java.util.*;

public class HashMapDemo {
    public static void main(String args[]) {

        HashMap<String,Integer> map = new HashMap<>();

        map.put("Ram",80);
        map.put("Ravi",90);
        map.put("Sita",75);
        map.put("Anu",95);

        Set<Map.Entry<String,Integer>> set = map.entrySet();

        Iterator<Map.Entry<String,Integer>> it = set.iterator();

        while(it.hasNext()) {
            Map.Entry<String,Integer> e = it.next();

            System.out.println(e.getKey()+" = "+e.getValue());
        }
    }
}