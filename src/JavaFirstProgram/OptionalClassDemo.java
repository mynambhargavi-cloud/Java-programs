package JavaFirstProgram;

import java.util.ArrayList;
import java.util.Optional;

public class OptionalClassDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		OptionalClassDemo obj=new OptionalClassDemo();
		/*String res=obj.getValue();
		if(res!=null)
		{
		System.out.println(res.toUpperCase());
	}
		else
		{
			System.out.println("Null pointer exception");
		}*/
		Optional<String> res=obj.getValue();
		if(res.isPresent())
		{
		System.out.println(res.get().toUpperCase());}
		else
		{
			System.out.println("Optional null");
		}
		if(res.isEmpty())
		{
			System.out.println("Optional null no value present");
		}
		else
		{
			System.out.println(res.get().toLowerCase());
		}
		//get() for getting value from container
		//values inside optional class
		//of() is used to keep the values inside the optional container
		//any data type allowed inside optional class
		Optional<String> str=Optional.of("Optional class");
		Optional<Integer> inte=Optional.of(123);
		ArrayList<String> list=new ArrayList<String>();
		list.add("apple");
		list.add("Banana");
		list.add("grapes");
		Optional<ArrayList<String>> arr=Optional.of(list);
		
		}
	    
   public Optional<String> getValue()
   {
	  // return Optional.empty();
	   return Optional.of("Bhargavi");
   }
}
