package JavaFirstProgram;

public class MainApplication {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
     SharedLogic obj=new SharedLogic();
     FirstThread t1=new FirstThread(obj);
     t1.start();
     //t1.join();
     FirstThread t2=new FirstThread(obj);
     t2.start();
	}

}
