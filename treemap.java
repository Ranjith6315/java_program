import java.util.*;
public class treemap {
    public static void main(String[] args) {
        TreeMap<Integer,String> s = new TreeMap<>();
        s.put(101, "Abc");
        s.put(102, "Xyz");
        s.put(103, "hja");
        s.put(104, "AAB");
        for(Map.Entry<Integer,String> Entry : s.entrySet()){
            System.out.println(Entry.getKey()+ " " + Entry.getValue());
        }
        
    }
}
