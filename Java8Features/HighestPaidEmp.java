package Java8Features;

import java.util.*;
import java.util.stream.*;

class Employee {
    String name, department;
    double salary;

    Employee(String name, String department, double salary) {
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public String toString() {
        return name + " (" + salary + ")";
    }
}

public class HighestPaidEmp {
    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
            new Employee("Ravi", "IT", 80000),
            new Employee("Arun", "IT", 60000),
            new Employee("Kumar", "HR", 40000),
            new Employee("Priya", "HR", 60000)
        );

        Map<String, Optional<Employee>> result =
            employees.stream()
                .collect(Collectors.groupingBy(
                    e -> e.department,
                    Collectors.maxBy(
                        Comparator.comparingDouble(e -> e.salary)
                    )
                ));

        result.forEach((k, v) ->
            System.out.println(k + " = " + v.orElse(null)));
    }
}
