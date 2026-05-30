package Collections;
import java.util.*;
public class LaunchLinkedList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/* LinkedList
		 * 1. Order is maintained (insertion order).
		 * 2. Duplicates are allowed.
		 * 3. Null values are allowed.
		 * 4. Internally uses a doubly linked list.
		 * 5. Performance - Fast insert/remove at ends (O(1)), slower random access (O(n)).
		 * 6. Use case - Best for frequent insertions/deletions, especially at the beginning or middle.
		 */
		/* Vector
		 * 1. Order is maintained (insertion order).
		 * 2. Duplicates are allowed.
		 * 3. Null values are allowed.
		 * 4. Internally uses a resizable array (like ArrayList).
		 * 5. Performance - Similar to ArrayList, but all methods are synchronized (thread-safe).
		 * 6. Use case - Legacy class, used when thread safety is required.
		 */

    LinkedList ll=new LinkedList();
    ll.add(10);
    ll.add(20);
    ll.add("Bhargavi");
    System.out.println(ll);
    ll.addFirst(11);
    ll.addLast(12);
    System.out.println(ll);
    ll.add(70);
    ll.offer(70);
    System.out.println(ll);
    LinkedList ll2=new LinkedList();
    ll2.add(100);
    ll2.add(200);
    ll2.addAll(ll);
    System.out.println(ll2);
    ll2.add(null);
   System.out.println(ll2);
   ll2.add(0, "Ganga");
   ll2.add(4,"Mynam");
   System.out.println(ll2);
   System.out.println(ll2.size());
   ll2.removeLast();
   ll2.removeFirst();
   ll2.remove(4);
   System.out.println(ll2);
   ll2.remove();
   System.out.println(ll2);
   
    
	}

}
