package JavaFirstProgram;

import java.util.Scanner;

//Find the element that appears once, while all others appear twice
/*
 “XOR can find the single element only when the frequency pattern is constrained
(like all others appear twice, or all others appear three times).
If frequencies are mixed, XOR alone cannot uniquely identify the single element.”
All duplicate numbers cancel each other:
1 ^ 1 = 0
2 ^ 2 = 0
0 ^ 4 = 4
Because duplicates cancel out:
Rearrange (XOR order doesn’t matter):
(1 ^ 1) ^ (2 ^ 2) ^ 4
= 0 ^ 0 ^ 4
= 4
 */
public class Practice1 {
  public static void main(String args[])
{
	  int[] arr= {4,1,2,1,2};
	 /* Scanner sc = new Scanner(System.in);

      // Ask for array size
      System.out.print("Enter number of elements: ");
      int n = sc.nextInt();

      int[] arr = new int[n];

      // Read elements
      System.out.println("Enter " + n + " elements:");
      for (int i = 0; i < n; i++) {
          arr[i] = sc.nextInt();
      }  */

	  int result=0;
	  for(int num:arr)
		  result=result^num;
	  System.out.println("Single element is:"+result);
  }
}
