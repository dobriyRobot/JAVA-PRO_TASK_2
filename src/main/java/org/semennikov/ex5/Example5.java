package org.semennikov.ex5;

import org.semennikov.common.Employee;

import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public class Example5 {
    public static void main(String[] args) {
        List<Employee> employees = List.of(
                new Employee("David", 24, "engineer"),
                new Employee("Andrew", 64, "locksmith"),
                new Employee("John", 34, "foreman"),
                new Employee("Silvester", 29, "engineer"),
                new Employee("Oleg", 25, "locksmith"),
                new Employee("Nikita", 27, "engineer"),
                new Employee("Jack", 44, "engineer")
        );

        List<String> result = employees.stream()
                .filter(employee -> Objects.equals(employee.getJobPosition(), "engineer"))
                .sorted(Comparator.comparingInt(Employee::getAge).reversed())
                .map(Employee::getName)
                .limit(3)
                .toList();

        System.out.println(result);
    }
}
