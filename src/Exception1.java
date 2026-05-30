class A{
	 void show(){
		  System.out.println("Mynam");
		}
	}
	class B extends A{
		A show()
		{
			System.out.println("Bhargavi");
			}
		}
		class C extends B{
			B show()
			{
				System.out.println("Ganga");
				}
			}
			class Exception1 extends C{
				 C show(){
					 System.out.println("Bhavana");
					}
				public static void main(String[] args){
					C c = new C();
					c.show();
				}
		}