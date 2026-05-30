 interface A{
	void show();
	default void msg()
	{
		System.out.println("Default method");
	}
	
    }
    interface B extends A
    {
    	void display();
       default void show1()
	{
		System.out.println("Show method1");
	}
    }
    class c implements B
    {
    	void display()
    	{
    		System.out.println("Display method");
    	}
    	void show()
    	{
    		System.out.println("Show method");
    	}
    }
    class Main
    {
    	public static void main(String[] args)
    	{
    		c obj=new c();
    		obj.display();
    		
    		
    	}
    }