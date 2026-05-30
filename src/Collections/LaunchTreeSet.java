package Collections;
import java.util.*;
public class LaunchTreeSet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/* TreeSet
		 * 1. output will be sorted order by default
		 * 2. duplicates not allowed
		 * 3.null values not allowed
		 * 4.Internally backed by a TreeMap (Red‑Black tree).
		 * 5.Always specify the type for clarity:This avoids raw type warnings.
		 * 6.HeadSet-elements < n / TailSet-elements >= n / SubSet between n and n+1..
		 * 7.performance-Slower (O(log n) for add/remove/search)
		 * 8.Use Case-When you need uniqueness and sorted data 
		 */
     TreeSet<Integer> ts=new TreeSet();
     ts.add(100);
     ts.add(50);
     ts.add(150);
     ts.add(25);
     ts.add(75);
     ts.add(125);
     ts.add(175);
     ts.add(100);
     //ts.add("sa");Integer cannot be cast to class java.lang.String 
    // ts.add(null);NullPointerException
     System.out.println(ts);
     System.out.println(ts.headSet(100));//elements < 100
     System.out.println(ts.tailSet(100));//elements >= 100
     System.out.println(ts.subSet(50, 150)); // between 50 and 150
    /* Iterator itr=ts.iterator();
     while(itr.hasNext())
     {
    	 System.out.println(itr.next());
     }
     for(Object o:ts)
     {
    	 System.out.println(o);
     }
     Iterator itr1=ts.descendingIterator();
     while(itr1.hasNext())
     {
    	 System.out.println(itr1.next());
     } */
     
     
     
//     System.out.println(ts);
//     System.out.println(ts.higher(160));
//     System.out.println(ts.ceiling(160));
//     System.out.println(ts.floor(160));
//     System.out.println(ts.lower(160));
//     System.out.println(ts.higher(176));
//     System.out.println(ts.ceiling(176));
//     System.out.println(ts.floor(176));
//     System.out.println(ts.lower(176));
//     ts.clone();
//     System.out.println(ts);
//     TreeSet ts1=new TreeSet();
//     ts1.add(100);
//     ts1.add(50);
//     ts1.add(150);
//     ts1.add(25);
//     ts1.add(75);
//     ts1.add(125);
//     ts1.add(175);
//     boolean b=ts.contains(100);
//     System.out.println(b);
//     boolean b1=ts.equals(ts1);
//     System.out.println(b1);
     
    
     
	}

}
