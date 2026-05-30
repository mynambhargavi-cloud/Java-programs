class Exception{
	public static void main(String[] args){
		try{
		int x = 1/0;
		System.out.println(x);
		}
		catch(ArithmeticException ae){
			System.out.println(ae);
		}
		//catch(Exception e){
			System.out.println("Exception handled");
		}
	}
   