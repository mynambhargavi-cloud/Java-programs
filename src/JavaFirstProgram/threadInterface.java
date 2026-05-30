package JavaFirstProgram;
//Sleep()-idle for that specific time
//Join()-is used to pause the execution of the current thread until
//the specified thread finishes its execution
public class threadInterface implements Runnable {
	@Override
	public void run()
	{   
	System.out.println("Current Thread name "+Thread.currentThread().getName());
	 for(int i=0;i<5;i++)
	 {
		 System.out.println("Runnable thread "+i);
		 try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	 }
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		threadInterface obj=new threadInterface();
		Thread t1=new Thread(obj);
		Thread t2=new Thread(obj);
		t1.setName("Thread-1");
		t2.setName("Thread-2");
		t1.start();
		t2.start();
	}

}
