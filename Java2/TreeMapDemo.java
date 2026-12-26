import java.util.*;

public class TreeMapDemo {
    public static void main(String args[]) {

        String text="java is easy java is powerful";

        TreeMap<String,Integer> map=new TreeMap<>();

        String words[]=text.split(" ");

        for(String w:words){
            if(map.containsKey(w))
                map.put(w,map.get(w)+1);
            else
                map.put(w,1);
        }

        System.out.println(map);
    }
}