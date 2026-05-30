package JavaFirstProgram;

import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

public class Practice2 {
    /*
     * Same letters, same frequency.
       Order of letters changes.
       Case and spaces are often ignored in practice.
       
       An anagram is a word or phrase formed by rearranging the letters 
       of another word or phrase, using all the original letters exactly once.
       
       "listen" → "silent"
       "earth" → "heart"
       "race" → "care"
     */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//1 way
       String s1="listen";
       String s2="silent";
       String sort1=Arrays.stream(s1.split(""))//// split into characters
    		              .sorted()//// sort them
    		              .collect(Collectors.joining());//// join back into string
       String sort2=Arrays.stream(s2.split(""))//// split into characters
	              .sorted()//// sort them
	              .collect(Collectors.joining());//// join back into string
       if (sort1.equals(sort2)) {
           System.out.println(s1 + " and " + s2 + " are anagrams.");
       } else {
           System.out.println(s1 + " and " + s2 + " are not anagrams.");
       }
       //2 way
       String sorted1 = Arrays.stream(s1.split("")).sorted().collect(Collectors.joining());
       String sorted2 = Arrays.stream(s2.split("")).sorted().collect(Collectors.joining());
       System.out.println(sorted1.equals(sorted2) ? "Anagram" : "Not Anagram");
       //3 way
       Map<String, Long> freq1 = Arrays.stream(s1.split(""))
               .collect(Collectors.groupingBy(c -> c, Collectors.counting()));

       Map<String, Long> freq2 = Arrays.stream(s2.split(""))
               .collect(Collectors.groupingBy(c -> c, Collectors.counting()));

       System.out.println(freq1.equals(freq2) ? "Anagram" : "Not Anagram");
       //4 way
       char[] arr1 = s1.toCharArray();
       char[] arr2 = s2.toCharArray();
      // System.out.println(arr1);
       Arrays.sort(arr1);
      // System.out.println(arr1);
       Arrays.sort(arr2);
     //  System.out.println(arr2);

       System.out.println(Arrays.equals(arr1, arr2) ? "Anagram" : "Not Anagram");
       //5 way
       String sorted3 = s1.chars()
               .sorted()
               .mapToObj(c -> String.valueOf((char)c))
               .collect(Collectors.joining());

       String sorted4 = s2.chars()
               .sorted()
               .mapToObj(c -> String.valueOf((char)c))
               .collect(Collectors.joining());

       System.out.println(sorted3.equals(sorted4) ? "Anagram" : "Not Anagram");

     //Example: Frequency Count (DSA‑style)
      boolean b=isAnagram("listen","silent");
      System.out.println(b);
	}
	 public static boolean isAnagram(String s1, String s2) {
 	    if (s1.length() != s2.length()) return false;

 	    int[] count = new int[26]; // assuming lowercase a-z

 	    for (char c : s1.toCharArray()) {
 	        count[c - 'a']++;
 	    }
 	    for (char c : s2.toCharArray()) {
 	        count[c - 'a']--;
 	    }

 	    for (int val : count) {
 	        if (val != 0) return false;
 	    }
 	    return true;
 	}



}
