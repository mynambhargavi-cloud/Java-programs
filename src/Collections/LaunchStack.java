package Collections;
import java.util.Stack;
public class LaunchStack {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      Stack s=new Stack();
      System.out.println(s.capacity());
      s.push(10);
      s.push(20);
      s.push(30);
      s.push(40);
      s.push(50);
      System.out.println(s);
      System.out.println("No. of elements: "+s.size());
      s.pop();
      System.out.println(s);
      System.out.println(s.peek());
      int top=s.size()-1;
      System.out.println(s.get(top));
      System.out.println(s.capacity());
	}

}
