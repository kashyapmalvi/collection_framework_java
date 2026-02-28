import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashSet;

public class hashset {
    public static void main(String[] args) {
        
        HashSet <Integer> hs = new HashSet<>();
        hs.add(1);
        hs.add(2);
        hs.add(3);
        hs.add(4);
        
        //check the element is in or not  
        System.out.println(hs.contains(5));

        ArrayList <Integer>al = new ArrayList<>();

        al.add(1);
        al.add(2);
        al.add(3);
        al.add(4);

        // check all the element is present in the hashset
        System.out.println(hs.containsAll(al));

        
        





    }
    
}
