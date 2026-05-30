package Collections;
import java.util.*;

public class CollectionsDemo {

    public static void main(String[] args) {
        ArrayList<Object> ar = new ArrayList<>();
        ar.add(10);
        ar.add("Bhargavi");
        ar.add(10.34);
        ar.add("Bhargavi");
        System.out.println(ar);
        System.out.println(ar.contains(10));
        ar.remove(10.34);
        System.out.println(ar);

        LinkedList<Object> ll = new LinkedList<>();
        ll.add(10);
        ll.add("Bhargavi");
        ll.add(10.34);
        ll.addFirst(5);
        ll.addLast(20);
        System.out.println(ll);
        System.out.println(ar.contains("Bhargavi"));
        ll.remove(0);
        System.out.println(ll);

        Set<String> hs = new HashSet<>();
        hs.add("Dog");
        hs.add("Cat");
        hs.add("Bird");
        hs.add("Dog");
        System.out.println(hs);
        System.out.println(ar.contains("Bird"));
        ArrayList<Integer> l = new ArrayList<>();
        l.add(10);
        l.add(50);
        l.add(40);
        l.add(20);
        l.add(30);
        System.out.println(l);

        // Sorting the list
        java.util.Collections.sort(l);
        System.out.println("Sorted list: " + l);

        // Reversing the list
        java.util.Collections.reverse(l);
        System.out.println("Reversed list: " + l);
        
        
    }
}
