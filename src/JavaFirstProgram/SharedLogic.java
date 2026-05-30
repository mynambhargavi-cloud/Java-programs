package JavaFirstProgram;

public class SharedLogic {
   public synchronized void print(int n)
   {
	   for(int i=0;i<n;i++)
	   {
		   System.out.println(Thread.currentThread().getName()+" "+i);
		   System.out.println("Table "+n*i);
	   }
   }
   public  void doAction(int x)
   {
	   synchronized(this) {
	   for(int i=0;i<x;i++)
	   {
		   System.out.println(Thread.currentThread().getName()+" "+i);
		   System.out.println("Table "+x*i);
	   }}
	   System.out.println("Synchronized blocks");
	   System.out.println("it executes until the block is completed");
	   System.out.println("remaining this will executes simultanuosly");
   }
}
