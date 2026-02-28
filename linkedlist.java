import java.util.LinkedList;

public class linkedlist {
    public static void main(String[] args) {
        
        
        LinkedList <Integer> ls = new LinkedList<>();
        ls.add(1);
        ls.add(2);
        ls.add(3);
        ls.add(4);

        System.out.println(ls);
        ls.addFirst(0); // add first 
        ls.addLast(5); // add last
        System.out.println(ls);

        ls.add(2, 8); // add at position

        System.out.println(ls);
        System.out.println(ls.getFirst()); // first element 
        System.out.println(ls.getLast());// add last
        System.out.println(ls.get(5)); // give index of the element 



        

    }
    
}
