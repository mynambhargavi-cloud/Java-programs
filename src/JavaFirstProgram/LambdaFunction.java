package JavaFirstProgram;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class LambdaFunction {

	
	public static void main(String[] args) {
		LambdaFunction obj= new LambdaFunction();
		obj.addMethod();
		// TODO Auto-generated method stub
		FunctionalInterfaceProgram lambda=(int a,int b) -> {
			return a+b;
		};
		FunctionalInterfaceProgram lambda1=(int a,int b) -> {
			return a*b;
		};
		
		//*************************************
		//predefined FunctionalInterfaces-Function,Predicate,consumer, supplier
		//Function-below is the example it provide apply() method in default
		// R apply(T)- R- o/p return any Data type,T- i/p accepted any Data type
		Function<String,Integer> l1= a ->  7;
		int s1=l1.apply("sd");
		System.out.println("Function Interface: "+s1);
		//Predicate-below is the example it provide test() method in default
		//  test(T)- T- i/p accepted any Data type , return type must be boolean
		Predicate<String> l2= a -> true;
		boolean s2=l2.test("sa");
		System.out.println("Predicate Interface: "+s2);
		//consumer-below is the example it provide accept() method in default
		//void accept(T)- T- i/p accepted any Data type ,no return type
		Consumer<String> l3= a -> System.out.println("Consumer Interface "+a);
		l3.accept("bhg");
		//supplier-below is the example it provide get() method in default
		// T get()= T-any return type ,i/p-not accept any data type
		Supplier l4= () ->  "Supplier";
		System.out.println("Supplier Interface: "+l4.get());
		//real time examples
		Function<String, Integer> stringLength = str -> str.length();
        System.out.println("Length: " + stringLength.apply("Hello"));
        System.out.println("Length: " + stringLength.apply("SpringBoot"));
        Predicate<Integer> isEven = num -> num % 2 == 0;
        System.out.println("Is 4 even? " + isEven.test(4));
        System.out.println("Is 7 even? " + isEven.test(7));
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie");
        Consumer<List<String>> printList = list -> list.forEach(System.out::println);
        printList.accept(names);
        Supplier<LocalDateTime> currentTimeSupplier = () -> LocalDateTime.now();
        System.out.println("Current time: " + currentTimeSupplier.get());
        Supplier<Double> randomNum= () -> Math.random();
        System.out.println("Random num: "+randomNum.get());
        Supplier<Integer> randomIntSupplier = () -> (int)(Math.random() * 100);
        System.out.println("Random num int : "+randomIntSupplier.get());
		//*****************************************************
		
		int output=lambda.add(10, 20);
		System.out.println(output);
		output=lambda1.add(10, 20);
		System.out.println(output);
	}
	public void addMethod()
	{
		FunctionalInterfaceProgram lambda1=(int a,int b) -> {
			return a-b;
		};
		FunctionalInterfaceProgram lambda2=(a,b) -> {
			return a/b;
		};
		FunctionalInterfaceProgram lambda3=(a,b) -> a*b;
	
		int output=lambda1.add(20, 10);
		System.out.println(output);
		output=lambda2.add(20, 20);
		System.out.println(output);
		output=lambda3.add(200, 20);
		System.out.println(output);
		// void accept()
		//FunctionalInterfaceProgram test=() -> System.out.println("testing");
		//test.accept();
		//void print(String info)
		/* FunctionalInterfaceProgram test=(String info) ->
		     {
		     System.out.println(info);
		     };
		     FunctionalInterfaceProgram test2=(info) ->
		     {
		     System.out.println(info);
		     };
		     FunctionalInterfaceProgram test3=(info) ->System.out.println(info);
		     FunctionalInterfaceProgram test4=info ->System.out.println(info);
		     
		 */
		
	}

}
