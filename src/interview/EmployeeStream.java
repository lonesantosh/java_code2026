package interview;

import java.util.*;
import java.util.stream.Collectors;

public class EmployeeStream {
    record Employee(int id,
                    String name,
                    String dept,
                    int salary){}
    static void main(String[] args) {

        List<Employee> emp= Arrays.asList(
                new Employee(1, "Santosh", "IT", 6500),
                new Employee(2, "Atish", "HR", 5500),
                new Employee(3, "Ravi", "IT", 5000),
                new Employee(4, "Omkar", "BPO", 3500),
                new Employee(5, "Rahul", "Sales", 8500),
                new Employee(6, "Digambar", "BPO", 7500),
                new Employee(7, "Suhas", "IT", 4000),
                new Employee(8, "Dipak", "HR", 8000));
//1.Find the highest-paid employee

        Employee highestPaid=emp.stream()
                .max(Comparator.comparingInt(Employee::salary))
                .get();
        System.out.println("Highest paid emp");
        System.out.println(highestPaid);

//Find the second-highest-paid employee
        Employee secondHighPaid=emp.stream()
                .sorted(Comparator.comparingInt(Employee::salary).reversed())
                .skip(1)
                .findFirst()
                .get();
        System.out.println("Second high paid salary emp");
        System.out.println(secondHighPaid);
//Find the lowest-paid employee
        Employee lowestPaid=emp.stream()
                .min(Comparator.comparingInt(Employee::salary))
                .get();
        System.out.println("Lowest paid salary employee");
        System.out.println(lowestPaid);

        System.out.println("Salary more than 7000 employees");
//Find employees salary more than 7,000
        emp.stream()
                .filter(sal-> sal.salary() >7000)
                .forEach(System.out::println);
        System.out.println("Group emp by] dept");
// Group employees by dept
        Map<String,List<Employee>> groupByDept=emp.stream()
                .collect(Collectors.groupingBy(Employee::dept));
        groupByDept.forEach((dept,data)-> System.out.println(dept+" : "+data));
//Count employees in each department

        System.out.println("Count employees in each department");
        Map<String, Long> deptEmpCount=emp.stream()
                .collect(Collectors.groupingBy(
                        Employee::dept,
                        Collectors.counting()));
        System.out.println(deptEmpCount);
//Find the highest salary in each department
        System.out.println("Find the highest salary in each department");
        Map<String, Optional<Employee>> deptWiseHighSal=emp.stream()
                .collect(Collectors.groupingBy(
                        Employee::dept,
                        Collectors.maxBy(Comparator.comparingInt(Employee::salary))
                ));
        System.out.println(deptWiseHighSal);
//Find the highest salary and dept name
        System.out.println("Find the highest **************** salary and dept name");

 //Find the lowest salary in each department
        System.out.println("Find the lowest salary in each department");
        Map<String,Optional<Employee>> deptWiseLowSal=emp.stream()
                .collect(Collectors.groupingBy(
                        Employee::dept,
                        Collectors.minBy(Comparator.comparingInt(Employee::salary))
                ));
        System.out.println(deptWiseLowSal);
//Find the average salary by department
        System.out.println("Find the average salary by department");
     Map<String,Double> deptWiseAvg=emp.stream()
             .collect(Collectors.groupingBy(
                     Employee::dept,
                     Collectors.averagingInt(Employee::salary)
             ));
        System.out.println(deptWiseAvg);
//Find the second-highest salary in each department
        System.out.println("Find the second-highest salary in each department");
Map<String,Optional<Integer>> secondHighSalOfDept=emp.stream()
        .collect(Collectors.groupingBy(
                Employee::dept,
                Collectors.collectingAndThen(Collectors.mapping(Employee::salary,Collectors.toList()),
                        list-> list.stream()
                                .distinct()
                                .sorted(Comparator.reverseOrder())
                                .skip(1)
                                .findFirst()
                        )
        ))    ;
        System.out.println(secondHighSalOfDept);
 //Sort employees by salary Ascending
        System.out.println("Sort employees by salary as Ascending");
        emp.stream()
                .sorted(Comparator.comparingInt(Employee::salary))
                .forEach(System.out::println);
//Sort employees by salary Descending
        System.out.println("Sort employees by salary as Descending");

//Sort employees by name Ascending
        System.out.println("Sort employees by name");
        emp.stream()
                .sorted(Comparator.comparing(Employee::name))
                .forEach(System.out::println);
//Sort employees by name Descending
        System.out.println("Sort employees by name");

//Sort by salary and then by name
        System.out.println("Sort by salary and then by name");
        emp.stream()
                .sorted(Comparator.comparingInt(Employee::salary).thenComparing(Employee::name))
                .forEach(System.out::println);
    }
}
