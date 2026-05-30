package Collections;
class A{
	static int abc = 15;
	static int b;
	void abcd(int a, int b){
		System.out.println(a+" "+b);
		}
	}
	class SwapNumbers extends A{
		public static void main(String[] args){
			int a = 15;
			SwapNumbers obj1 = new SwapNumbers();
			A obj2 = new SwapNumbers();
			//SwapNumber obj3 = new A();
			A obj4 = new A();
			obj1.abc = 20;
			obj2.b = 10;
			//obj3.abcd(abc,a);
			new A().abcd(abc,a);
			//obj4.a = 20;
			obj4.b = 17;
			new SwapNumbers().abcd(abc,a);
		}
	}