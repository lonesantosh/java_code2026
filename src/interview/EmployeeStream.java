package interview;

import java.time.LocalDate;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class EmployeeStream {
    public record Employee(int id,
                           String name,
                           String dept,
                           int salary,
                           LocalDate dob){}
    static void main(String[] args) {
        List<Employee> emp = Arrays.asList(
                new Employee(1, "Santosh", "IT", 9500, LocalDate.of(1997, 3, 18)),
                new Employee(2, "Atish", "HR", 5500, LocalDate.of(2020, 2, 20)),
                new Employee(3, "Ravi", "IT", 7500, LocalDate.of(1997, 5, 15)),
                new Employee(4, "Omkar", "BPO", 3500, LocalDate.of(1998, 11, 10)),
                new Employee(5, "Rahul", "Sales", 8500, LocalDate.of(1991, 4, 25)),
                new Employee(6, "Atish", "BPO", 7500, LocalDate.of(2020, 1, 5)),
                new Employee(7, "Suhas", "IT", 4000, LocalDate.of(2020, 8, 18)),
                new Employee(8, "Aryan", "QA", 5500, LocalDate.of(2013, 6, 7)),
                new Employee(9, "Dipak", "HR", 8000, LocalDate.of(1997, 12, 8))
        );

//1.Find the highest-paid employee

        Employee highestPaid=emp.stream()
                .max(Comparator.comparingInt(Employee::salary))
                .get();
        System.out.println("Highest paid emp");
        System.out.println(highestPaid);

//Find the second-highest-paid employee
        System.out.println("Second high paid salary emp");
        Employee secondHighPaid=emp.stream()
                .sorted(Comparator.comparingInt(Employee::salary).reversed())
                .skip(1)
                .findFirst()
                .get();

        System.out.println(secondHighPaid);

//Find the lowest-paid employee
        System.out.println("Lowest paid salary employee");
        Employee lowestPaid=emp.stream()
                .min(Comparator.comparingInt(Employee::salary))
                .get();
            System.out.println(lowestPaid);

//Find employees salary more than 7,000
        System.out.println("Salary more than 7000 employees");

        emp.stream()
                .filter(sal-> sal.salary() >7000)
                .forEach(System.out::println);

// Group employees by dept
        System.out.println("Group emp by dept");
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
        System.out.println("Find the highest salary and dept name");
Map<String,Optional<Employee>> eachDept_HighSal=emp.stream()
        .collect(Collectors.groupingBy(
                Employee::dept,
 Collectors.maxBy(Comparator.comparingInt(Employee::salary))
                ));
eachDept_HighSal.forEach((dept,data)->
        System.out.println(dept+" : "+data.get().salary));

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
        emp.stream()
                .sorted(Comparator.comparingDouble(Employee::salary)
                        .reversed())
                .forEach(System.out::println);

//Sort employees by name Ascending
        System.out.println("Sort employees by name");
        emp.stream()
                .sorted(Comparator.comparing(Employee::name))
                .forEach(System.out::println);

//Sort employees by name Descending
        System.out.println("Sort employees by name");
        emp.stream()
                .sorted(Comparator.comparing(Employee::name)
                        .reversed())
                .forEach(System.out::println);

//Sort by salary and then by name
        System.out.println("Sort by salary and then by name");
        emp.stream()
                .sorted(Comparator.comparingInt(Employee::salary).thenComparing(Employee::name))
                .forEach(System.out::println);

//Find employees whose names start with 'S'
        System.out.println("Find employees whose names start with 'S'");
        emp.stream()
                .filter(name-> name.name.startsWith("S"))
                .forEach(System.out::println);

//Find the youngest employee
        System.out.println("Find the youngest employee");
        emp.stream()
                .max(Comparator.comparing(Employee::dob))
                .ifPresent(System.out::println);
//Find the oldest employee
        System.out.println("Find the oldest employee");
        emp.stream()
                .min(Comparator.comparing(Employee::dob))
                .ifPresent(System.out::println);

//Find the total salary of all employees
        System.out.println("Find the total salary of all employees");
        int totalSal_allEmp=emp.stream()
                .mapToInt(Employee::salary)
                .sum();
        System.out.println(totalSal_allEmp);

//Find employees with duplicate salaries
        System.out.println("Find employees with duplicate salaries");
        Map<Integer, Long> salaryCount = emp.stream()
                .collect(Collectors.groupingBy(
                        Employee::salary,
                        Collectors.counting()
                ));

        emp.stream()
                .filter(e -> salaryCount.get(e.salary()) > 1)
                .forEach(System.out::println);

//Find departments which is  having more than Two employees
        System.out.println("Find dept which is  having more than Two employees");
               Map<String,Long> moreThan_TwoEmpInDept=emp.stream()
                .collect(Collectors.groupingBy(
                        Employee::dept,Collectors.counting()
                ));
        moreThan_TwoEmpInDept.entrySet()
                .stream()
                .filter(e-> e.getValue()>=2)
                .forEach(System.out::println);

 //Convert Employee List into Map using employee ID as key
        System.out.println("Convert Employee List into Map using employee ID as key");
        Map<Integer,Employee> result=emp.stream()
                .collect(Collectors.toMap(Employee::id, Function.identity()));
        System.out.println(result);

//Find the top three highest-paid employees
        System.out.println("Find the top three highest-paid employees");
        emp.stream()
                .sorted(Comparator.comparingInt(Employee::salary).reversed())
                .limit(3)
                .forEach(System.out::println);
// Get emp whose DOB is greater than 1995 and dept=IT
        System.out.println("Get emp whose DOB is greater than 2020 and dept=IT");
        List<Employee> dobAndDept = emp.stream()
                .filter(e -> e.dob().isAfter(LocalDate.of(1995, 12, 31)))
                .filter(e -> e.dept().equals("IT"))
                .toList();
        dobAndDept.forEach(System.out::println);

// Group emp by name
        System.out.println("Group emp by name");
        Map<String, List<Employee>> groupByNames = emp.stream()
                .collect(Collectors.groupingBy(Employee::name));

        groupByNames.forEach((name, empList) ->
                System.out.println(name + " = " + empList));

//Increase salary  by 3000 of BPO dept
        System.out.println("Increase salary  by 3000 of BPO dept");
        List<Employee> updatedSalary = emp.stream()
                .map(e -> e.dept().equals("BPO")
                        ? new Employee(e.id(), e.name(), e.dept(),
                        e.salary() + 3000, e.dob())
                        : e)
                .toList();
        updatedSalary.forEach(System.out::println);

// Filter employees by IT dept and salary is above 5000 then sort them by salary desc and convert names into uppercase
System.out.println("Filter emp by IT dep and salary is above 5000 and sort them by salary desc and convert names into uppercase");

List<String> above5k_IT=emp.stream()
        .filter(e-> e.dept.equals("IT"))
        .filter(e-> e.salary()>5000)
        .sorted((e1,e2)-> e2.salary()-e1.salary())
        .map(e-> e.name.toUpperCase())
        .toList();
        System.out.println(above5k_IT);

    }
}
