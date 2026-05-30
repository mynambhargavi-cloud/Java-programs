package Collections;
import java.util.*;
public class LaunchPriorityQueue {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     PriorityQueue pq=new PriorityQueue();
     pq.add(1000);
     pq.add(250);
     pq.add(1250);
     pq.add(750);
     pq.add(750);
     //System.out.println(pq);
     Iterator itr=pq.iterator();
     while(itr.hasNext())
     {
    	 System.out.println(itr.next());
     }
     for(Object o:pq)
     {
    	 System.out.println(o);
     }
     
	}

}
