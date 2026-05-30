package Collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class collection1 {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> list1 = new ArrayList<>(Arrays.asList(10, 20, 30, 40));
		List<Integer> list2 = new ArrayList<>(Arrays.asList(20, 40));
		list1.removeAll(list2);
		System.out.println("To get unique elements in two lists: "+list1);
		List<Integer> list3 = new ArrayList<>(Arrays.asList(10, 20, 30, 40));
		List<Integer> list4 = new ArrayList<>(Arrays.asList(20, 40));
		list3.retainAll(list4);
		System.out.println("To get common elements in two lists: "+list3);
     ArrayList<Employee> ar=new ArrayList<>();
     ar.add(new Employee(10,"Bhargavi",4000));
     ar.add(new Employee(20,"Bhargavi",6000));
     ar.add(new Employee(30,"Bhargavi",5000));
     for(Employee arr:ar)
     {
     System.out.println(arr);
	}
     Employee check=new Employee(10,null,0);
     System.out.println(ar.contains(check));
	}
}
class Employee
{
	private int id;
	private String name;
	private double salary;
	public Employee(int id,String name,double salary)
	{
		this.id=id;
		this.name=name;
		this.salary=salary;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	 public String toString() {
	        return "Employee{id=" + id + ", name='" + name + "', salary=" + salary + "}";
	    }
	 public boolean equals(Object o) {
	        if (this == o) return true;
	        if (o == null || getClass() != o.getClass()) return false;
	        Employee employee = (Employee) o;
	        return id == employee.id;
	    }

	    @Override
	    public int hashCode() {
	        return Objects.hash(id);
	    }
}
