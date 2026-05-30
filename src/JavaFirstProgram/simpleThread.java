package JavaFirstProgram;

//Sleep()-idle for that specific time
//Join()-is used to pause the execution of the current thread until
//the specified thread finishes its execution
public class simpleThread extends Thread {
	@Override
	public void run()
	{
		int n=5;
		for(int i=0;i<n;i++)
		{
			System.out.println("Current Thread name "+Thread.currentThread().getId());
			System.out.println("Thread "+i);
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println("Going back to excecute from sleep method");
		}
	}
	public static void main(String[] args) throws InterruptedException
	{
		simpleThread t1=new simpleThread();
		simpleThread t2=new simpleThread();
		t1.start();
		t1.join();
		t2.start();
	}

}
