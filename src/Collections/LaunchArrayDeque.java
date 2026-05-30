package Collections;
import java.util.*;
public class LaunchArrayDeque {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     ArrayDeque ad=new ArrayDeque();
     ad.add(10);
     ad.add(10);
     ad.add("mynam");
     ad.add(31.3);
     ad.addFirst("Bhargavi");
     ad.addLast(100);
     System.out.println(ad);
//     Iterator itr=ad.iterator();
//     while(itr.hasNext())
//     {
//    	 System.out.println(itr.next());
//     }
//     for(Object o:ad)
//     {
//    	 System.out.println(o);
//     }
//     Iterator itr1=ad.descendingIterator();
//     while(itr1.hasNext())
//     {
//    	 System.out.println(itr1.next());
//     }
//     
     
     
     ad.removeFirst();
     ad.removeLast();
     System.out.println(ad);
     ad.remove();
     System.out.println(ad);
     Object o=ad.getFirst();
     Object o1=ad.getLast();
     System.out.println(o);
     System.out.println(o1);
	}

}
