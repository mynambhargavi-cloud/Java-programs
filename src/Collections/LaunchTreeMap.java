package Collections;
import java.util.HashMap;
import java.util.TreeMap;
public class LaunchTreeMap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/* TreeMap
		 * 1. Stores data in key-value pairs.
		 * 2. Uses put(key, value) to add elements.
		 * 3. Keys must be unique — duplicate keys overwrite old values.
		 * 4. Duplicate values are allowed.
		 * 5. Null keys are NOT allowed (NullPointerException).
		 * 6. Multiple null values are allowed.
		 * 7. Maintains keys in sorted order (natural ordering or custom Comparator).
		 * 8. Internally backed by a TreeMap (Red-Black tree).
		 * 9. Performance: O(log n) for put/get/remove (slower than HashMap/LinkedHashMap).
		 * 10. Provides range views: headMap(), tailMap(), subMap().
		 * 11. Use case: When you need fast lookups **and** sorted keys.
		 */

		TreeMap<Integer, String> tm = new TreeMap<>();
        tm.put(1,"Bhargavi");
        tm.put(3,"Ganga");
        tm.put(4,"Bhavana");
        tm.put(3, "Ga");          // replaces "Ganga"
        // tm.put(null, "bgg");   // ❌ Null key not allowed (NullPointerException)
        tm.put(6, null);          // null value allowed
        tm.put(5, null);          // another null value

        System.out.println(tm);             // always sorted by keys
        System.out.println(tm.keySet());    // keys in sorted order
        System.out.println(tm.values());    // values in sorted order of keys
        System.out.println(tm.entrySet());  // entries in sorted order of keys
        System.out.println(tm.get(3));      // prints "Ga"
        System.out.println(tm.size()); 
	}

}
