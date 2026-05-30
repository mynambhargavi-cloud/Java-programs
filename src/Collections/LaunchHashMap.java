package Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
public class LaunchHashMap {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*HashMap
		 * 1.it store the data in key-value pair
		 * 2.we use put() method to add element
		 * 3.keys must be unique- if we give any value to a;ready available key then
		     it will update with the latest value
		     (it means like duplicates keys and values are allowed)
		 * 4.it internally follows hash code technology
		 */
		/* HashMap
		 * 1. Stores data in key-value pairs.
		 * 2. We use put(key, value) to add elements.
		 * 3. Keys must be unique — if you put a value for an existing key, the old value is replaced.
		 *    (Duplicate keys not allowed, but duplicate values are allowed.)
		 * 4. Internally uses hashing (hash table).
		 * 5. Nulls:
		 *    - One null key is allowed.
		 *    - Multiple null values are allowed.
		 * 6. Order is not maintained (iteration order is unpredictable).
		 * 7. Performance: Very fast (average O(1) for put/get/remove).
		 * 8. Not synchronized (not thread-safe). For thread-safe version, use ConcurrentHashMap or Collections.synchronizedMap().
		 * 9. Iteration: You can iterate over keys, values, or entries using keySet(), values(), and entrySet().
		 * 10. Use case: Best for fast lookups and mappings when order doesn’t matter.
		 */

          HashMap hm=new HashMap();
          hm.put(1,"Bhargavi");
          hm.put(3,"Ganga");
          hm.put(4,"Bhavana");
          hm.put(3, "Ga");
          hm.put(null, "bgg");
          hm.put(null, "bgga");
          hm.put(6, null);
          hm.put(5, null);
          System.out.println(hm);
          System.out.println(hm.keySet());
          System.out.println(hm.values());
          System.out.println(hm.entrySet());
          System.out.println(hm.get(3));
          System.out.println(hm.size());
          /* LinkedHashMap
           * 1. Stores data in key-value pairs.
           * 2. Uses put(key, value) to add elements.
           * 3. Keys must be unique — duplicate keys overwrite old values.
           * 4. Duplicate values are allowed.
           * 5. Allows one null key and multiple null values.
           * 6. Maintains insertion order (unlike HashMap).
           * 7. Internally uses hash table + doubly linked list to preserve order.
           * 8. Performance: Slightly slower than HashMap (because of order tracking), but still O(1) average for put/get/remove.
           * 9. Iteration order is predictable (same as insertion order).
           * 10. Use case: When you need fast lookups **and** predictable iteration order.
           */
          LinkedHashMap<Integer, String> lhm = new LinkedHashMap<>();
          lhm.put(1,"Bhargavi");
          lhm.put(3,"Ganga");
          lhm.put(4,"Bhavana");
          lhm.put(3, "Ga");          // replaces "Ganga"
          lhm.put(null, "bgg");      // null key allowed
          lhm.put(null, "bgga");     // replaces "bgg"
          lhm.put(6, null);          // null value allowed
          lhm.put(5, null);          // another null value

          System.out.println(lhm);             // maintains insertion order
          System.out.println(lhm.keySet());    // keys in insertion order
          System.out.println(lhm.values());    // values in insertion order
          System.out.println(lhm.entrySet());  // entries in insertion order
          System.out.println(lhm.get(3));      // prints "Ga"
          System.out.println(lhm.size());      // prints 5
           
           
          
          }

}

