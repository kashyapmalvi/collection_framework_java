import java.util.ArrayList;

class arraylist{
    public static void main(String[] args) {
        ArrayList <Integer> list = new ArrayList<>();
        
        list.add(1);
        list.add(2);
        list.add(3);

        //for size use .size() function
        System.out.println(list.size());

        // for set element in arraylist
        list.set(2,5);
        System.out.println(list);
    
    }
}