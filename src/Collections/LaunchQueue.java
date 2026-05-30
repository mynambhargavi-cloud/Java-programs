package Collections;
import java.util.*;
public class LaunchQueue {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      Queue q=new ArrayDeque();
      q.add(10);
      q.add(20);
      q.add(30);
      q.add(40);
      System.out.println(q);
      q.remove();
      System.out.println(q);
      }
}
