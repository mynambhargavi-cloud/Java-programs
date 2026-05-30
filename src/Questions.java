 interface  A{
	void show();
	//void msg2();
	default void msg()
	{
		System.out.println("Default method");
	}
	
    }
    class B implements A
    {
    	public void show()
    	{
    		System.out.println("Draw method");
    	}
    	// void msg3()
    	//{
    		//System.out.println("Default method");
    	//}
    }
    class Questions
    {
    	public static void main(String[] args)
    	{
    		B obj=new B();
    		obj.msg();
    		obj.show();
    		//obj.msg3();
    	}
    }
	