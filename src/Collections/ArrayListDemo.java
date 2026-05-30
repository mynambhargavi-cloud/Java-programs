package Collections;

import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;
public class ArrayListDemo {

  public static void main(String[] args) {
	  /* ArrayList
	   * 1. Order is maintained (insertion order).
	   * 2. Duplicates are allowed.
	   * 3. Null values are allowed.
	   * 4. Internally uses a resizable array.
	   * 5. Performance - Fast random access (O(1)), slower insert/remove in the middle (O(n)).
	   * 6. Use case - Best for frequent access and iteration.
	   */

	  // Arrays.asList-quick, concise, but fixed-size.
	  /*
Creates a fixed-size list backed by the original array.
You can read and update elements (names.set(0, "Alex") works).
But you cannot add or remove elements (names.add("David") will throw UnsupportedOperationException). 
	   * */
		List<String> list= Arrays.asList("ab","ac","ad");
		System.out.println(list);
		//list.add("ae");UnsupportedOperationException
		//list.remove(0);UnsupportedOperationException
		list.set(1, "a");
		System.out.println(list);
		/*
		 * Creates a resizable ArrayList.
         You can freely add, remove, and update elements.
         More flexible if you plan to modify the list later.
		 */
		List<String> names = new ArrayList<>();
		names.add("Alice");
		names.add("Bob");
		names.add("Charlie");
		System.out.println(names);
		names.add("bhargavi");
		System.out.println(names);
		names.remove(0);
		System.out.println(names);
		names.set(0, "ben");
		System.out.println(names);
		/*
		 * Yes — you can easily turn the fixed‑size list from Arrays.asList(...) 
		 * into a fully dynamic list. The trick is to wrap it in a new ArrayList. 
		 * That way you get the short syntax of Arrays.asList but the flexibility 
		 * of ArrayList.
		 */
		List<String> list1=  new ArrayList<>(Arrays.asList("one","two","three"));
		System.out.println(list1);
		list1.add("four");
		System.out.println(list1);
		list1.remove(0);
		System.out.println(list1);
		list1.set(0, "five");
		System.out.println(list1);
		
		
  }
}
