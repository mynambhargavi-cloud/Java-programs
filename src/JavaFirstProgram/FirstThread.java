package JavaFirstProgram;

public class FirstThread extends Thread {
	
	SharedLogic sharedlogic;
	public FirstThread(SharedLogic sharedlogic)
	{
		this.sharedlogic=sharedlogic;
	}
	@Override
	public void run()
	{
		sharedlogic.print(5);
		sharedlogic.doAction(4);
	}

}
