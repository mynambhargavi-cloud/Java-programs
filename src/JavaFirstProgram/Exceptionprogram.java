package JavaFirstProgram;

public class Exceptionprogram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     int a=10;
     int b=0;
     double res=0;
    // String c=a/b;
     try
     {
     res=a/b;
     }
     catch(Exception e)
     {
    	 System.out.println("0 not allowed");
     }
     System.out.println(res);
	}

}
