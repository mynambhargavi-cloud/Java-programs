abstract class ABC{
		abstract void A();
			
		}
		class Program extends ABC{
			void A()
			{
				System.out.println("A method");
			}
			public static void main(String[] args){
					ABC obj = new Program();
					obj.A();
			}
		}
