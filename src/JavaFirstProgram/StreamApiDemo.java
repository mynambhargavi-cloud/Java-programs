package JavaFirstProgram;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class StreamApiDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     ArrayList<Employee> list= getAllEmployees();
     System.out.println(list);
     //get all employes whose salary > 26000
     ArrayList<Employee> list2=new ArrayList<>();
     for(Employee emp:list)
     {
    	 if(emp.getSalary() >= 27000) {
    		 list2.add(emp);
     }
     }
     System.out.println(list2);
     System.out.println("*******");
     //1.convert colletions to sream 
     Stream<Employee> streamobj= list.stream();
     //2.operation for filtering employee objects
     //filter(Predicate)-conditions= filter always takes a predicate as a argument
    // predicate implementation pass to filter method
    Predicate<Employee> p= emp -> emp.getSalary()>27000;
    Stream<Employee> p1=streamobj.filter(p);
    // from filtered stream covert to result
    List<Employee> result= p1.toList();
    //forEach-consumer
    result.forEach(e -> System.out.println(e));
    //System.out.println(result);
    System.out.println("*******");
    //stream api pipeline
 list.stream().filter(emp -> emp.getSalary()>29000).forEach(e ->System.out.println(e));
	}
    public static ArrayList<Employee> getAllEmployees()
    {
    	Employee e1=new Employee(1,"Bhargavi",23,27000);
    	Employee e2=new Employee(2,"Bhavani",24,29000);
    	Employee e3=new Employee(3,"Vijitha",22,25000);
    	Employee e4=new Employee(4,"Sowmya",21,30000);
    	Employee e5=new Employee(5,"Bhavana",23,25000);
    	Employee e6=new Employee(6,"manasa",22,27000);
    	ArrayList<Employee> list1= new ArrayList<Employee>();
    	list1.add(e1);
    	list1.add(e2);
    	list1.add(e3);
    	list1.add(e4);
    	list1.add(e5);
    	list1.add(e6);
    	return list1;
    }
}
