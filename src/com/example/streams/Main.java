package com.example.streams;

import java.text.DecimalFormat;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee(1, "Alice", "IT", 60000),
                new Employee(2, "Bob", "Finance", 45000),
                new Employee(3, "Charlie", "IT", 70000),
                new Employee(4, "David", "HR", 40000),
                new Employee(5, "Eva", "Finance", 80000)
        );

        // 1) Filter: salary > 50000
        List<Employee> highEarners = employees.stream()
                .filter(e -> e.getSalary() > 50000)
                .collect(Collectors.toList());
        System.out.println("Employees with salary > 50000 → " +
                highEarners.stream().map(Employee::getName).collect(Collectors.joining(", ")));

        // 2) Map to uppercase names
        List<String> uppercaseNames = employees.stream()
                .map(Employee::getName)
                .map(String::toUpperCase)
                .collect(Collectors.toList());
        System.out.println("Names in uppercase → " + uppercaseNames);

        // 3) Grouping by department (as Employee objects)
        Map<String, List<Employee>> grouped = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment));
        // Convert to map of names for nicer printing
        Map<String, List<String>> groupedNames = grouped.entrySet().stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        e -> e.getValue().stream().map(Employee::getName).collect(Collectors.toList())
                ));
        System.out.println("Grouped by department → " + groupedNames);

        // 4) Sort by salary descending
        List<Employee> sortedBySalaryDesc = employees.stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                .collect(Collectors.toList());
        System.out.println("Sorted by salary → " +
                sortedBySalaryDesc.stream().map(Employee::getName).collect(Collectors.joining(", ")));

        // 5) Aggregation: average salary
        OptionalDouble avgOpt = employees.stream()
                .mapToDouble(Employee::getSalary)
                .average();
        double avgSalary = avgOpt.orElse(0.0);
        DecimalFormat df = new DecimalFormat("#,###.##");
        System.out.println("Average salary → " + df.format(avgSalary));

        // 6) Optional: safely get first employee
        Optional<Employee> firstOpt = employees.stream().findFirst();
        System.out.println("First employee (Optional) → " + firstOpt.map(Employee::getName).orElse("None"));

        // 7) Custom functional interface: BonusCalculator gives 10% bonus
        BonusCalculator tenPercent = salary -> salary * 1.10; // returns salary + 10%
        System.out.println("Bonus salaries printed →");
        employees.forEach(e -> {
            double newSalary = tenPercent.calculate(e.getSalary());
            System.out.println("  " + e.getName() + ": " + df.format(newSalary));
        });

        // Extra: show how to update Employee objects (if desired)
        // If you want to set the new salary on each employee:
        employees.forEach(e -> e.setSalary(tenPercent.calculate(e.getSalary())));
        System.out.println("Salaries updated in-place.");
        System.out.println("Employees after applying bonus: " + employees);
    }
}
