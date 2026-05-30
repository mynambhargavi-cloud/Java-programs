package JavaFirstProgram;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class StreamApiExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*
		 * Terminal Operations (produce real results)
		 * 1.forEach(Consumer<T>) → perform an action on each element
		 * list1.stream().forEach(e -> System.out.println(e.getName()));
           2.collect(Collectors) → gather results into a collection
           Map<Integer,String> empMap = list1.stream()
                  .collect(Collectors.toMap(Employee::getId, Employee::getName));
           System.out.println(empMap);
           3.reduce(BinaryOperator<T>) → reduce elements to a single value
           int totalSalary = list1.stream()
                       .map(Employee::getSalary)
                       .reduce(0, Integer::sum);
                        System.out.println(totalSalary);
           4.anyMatch(Predicate<T>) → returns true if any element matches
           boolean hasHighSalary = list1.stream().anyMatch(e -> e.getSalary() > 29000);
           5.allMatch(Predicate<T>) → returns true if all elements match
           boolean allAdults = list1.stream().allMatch(e -> e.getAge() > 18);
           6.noneMatch(Predicate<T>) → returns true if no elements match
           boolean noTeenagers = list1.stream().noneMatch(e -> e.getAge() < 20);
           7.max(Comparator<T>) / min(Comparator<T>) → find max/min element
           Optional<Employee> maxSalaryEmp = list1.stream()
                         .max(Comparator.comparing(Employee::getSalary));
           System.out.println(maxSalaryEmp.get());


		 */
    ArrayList<Employee> list1 =StreamApiDemo.getAllEmployees();
    ArrayList<Employee> list=new ArrayList<Employee>();
    Optional<Employee> o=list.stream().findFirst();
    System.out.println("00 "+o);
    Optional<Employee> op=list1.stream().findFirst();
    System.out.println(op);
    Optional<Employee> op1=list1.stream().filter(e -> e.getAge()>23).findFirst();
    System.out.println(op1);
    Optional<Employee> op2=list1.stream().filter(e -> e.getAge()>20).findAny();
    System.out.println(op2);
    Long i=list1.stream().count();
    System.out.println(i);
    Long i1=list1.stream().filter(e -> e.getAge()>21).count();
    System.out.println(i1);
    List<String> names=list1.stream().map(e -> e.getName()).collect(Collectors.toList());
    System.out.println("Names: "+names);
    List<Integer> ages = list1.stream()
            .map(Employee::getAge)    // Function<Employee,Integer>
            .collect(Collectors.toList());
    System.out.println("Ages: " + ages);
    // 3. Increase salary by 10% and collect new salaries
    List<Double> newSalaries = list1.stream()
                                    .map(e -> e.getSalary() * 10) // Function<Employee,Double>
                                    .collect(Collectors.toList());
    System.out.println("New Salaries: " + newSalaries);
    List<String> summaries = list1.stream()
            .map(e -> e.getName() + " (" + e.getAge() + " yrs)")
            .collect(Collectors.toList());
   System.out.println("Summaries: " + summaries);
   //sorted() → sorts elements (natural order or with a Comparator)
   List<Employee> sort=list1.stream().filter(e -> e.getSalary()>25000).sorted(Comparator.comparing(Employee::getSalary)).toList();
   System.out.println("Sorted: " + sort);
   //distinct() → removes duplicates
   List<Integer> n1=list1.stream().map(Employee::getAge).distinct().toList();
   System.out.println("distinct: "+n1);
   //limit(n) → takes only the first n elements
   list1.stream().limit(3).forEach(System.out::println);
   //skips the first n elements
   list1.stream().skip(2).forEach(System.out::println);
   //peek(Consumer<T>) → lets you look at elements during processing (often for debugging)
   list1.stream().peek(System.out::println).count();



    
	}

}
