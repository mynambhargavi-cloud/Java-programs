package Collections;
import java.util.*;
public class Example {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     LinkedList ll=new LinkedList();
     ll.add(10);
     ll.add(20);
     ll.add(30);
     ll.add(40);
     ll.add(50);
     LinkedList ll2=new LinkedList();
     ll2.addAll(ll);
     for(int i=0;i<ll2.size();i=i+2)
     {
    
    		System.out.println(ll2.get(i)); 
    	   
    	 }
    	 
	}

}
