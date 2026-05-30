package Collections;
import java.util.*;
public class LaunchHashSet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	/*LinkedHashSet
	 * 1.order is maintained
	 * 2.duplicates are not allowed
	 * 3.null values are allowed
	 * 4.internally uses hashing technique hash table+linked list to preserve order.
  	 * 5.Performance-Slightly slower (tracks order)
  	 * 6.use case-When you need uniqueness and insertion order
	 */
      LinkedHashSet hs=new LinkedHashSet();
      hs.add(5);
      hs.add(28);
      hs.add(19);
      hs.add(15);
      hs.add(20);
      hs.add(null);
      System.out.println(hs);
     /* Iterator itr=hs.iterator();
      while(itr.hasNext())
      {
     	 System.out.println(itr.next());
      }
      for(Object o:hs)
      {
     	 System.out.println(o);
      }*/
      /*HashSet
  	 * 1.order is not maintained
  	 * 2.duplicates are not allowed
  	 * 3.null values are allowed
  	 * 4.internally uses hashing technique hash table
  	 * 5.Performance-Faster (no order tracking)
  	 * 6.use case-When you just need uniqueness, no order
  	 */
      HashSet set=new HashSet();
      set.add(10);
      set.add(30);
      set.add(20);
      set.add(40);
      set.add(null);
      System.out.println(set);
     
      
      

}
}
