package JavaFirstProgram;

public class EmployeeApplication {

	public static void main(String[] args) {
		
		// TODO Auto-generated method stub
		FunctionalIneterface2 lam= emp -> {
			System.out.println(emp);
			System.out.println("Employee objects created "+emp.getName());
			
		};
		Employee emp=new Employee(1,"Bharagvi");
		lam.print(emp);
	}

}
