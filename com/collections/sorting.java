package com.collections;
import java.util.*;

class Employee {
    String name;
    int salary;

    Employee(String name, int salary) {
        this.name = name;
        this.salary = salary;
    }

    public String toString() {
        return name + " : " + salary;
    }
}

public class sorting {
    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
            new Employee("A", 30000),
            new Employee("B", 80000),
            new Employee("C", 50000),
            new Employee("D", 90000),
            new Employee("E", 70000)
        );

        PriorityQueue<Employee> pq =
            new PriorityQueue<>(
                Comparator.comparingInt(e -> e.salary)
            );

        for (Employee e : employees) {
            pq.offer(e);

            if (pq.size() > 3) {
                pq.poll();
            }
        }

        List<Employee> result = new ArrayList<>();

        while (!pq.isEmpty()) {
            result.add(pq.poll());
        }

        Collections.reverse(result);

        result.forEach(System.out::println);
    }
}