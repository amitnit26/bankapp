package com.practice.java8;

import java.util.List;

public class EmployeeApplication {

    public static void main(String[] args) {

        List<Employee> employees = EmployeeDataGenerator.getEmployees();
        EmployeeService service = new EmployeeService();

        System.out.println("Employees with salary > 80000:");
        service.getEmployeesWithSalaryGreaterThan(employees, 80000)
                .forEach(System.out::println);

        System.out.println("\nIT Employees:");
        service.getEmployeesByDepartment(employees, "IT")
                .forEach(System.out::println);

        System.out.println("\nSorted by Salary:");
        service.sortBySalary(employees)
                .forEach(System.out::println);

        System.out.println("\nEmployee Names:");
        service.getEmployeeNames(employees)
                .forEach(System.out::println);

        System.out.println("\nTotal Salary Expense:");
        System.out.println(service.getTotalSalaryExpense(employees));

        System.out.println("\nFind Employee By ID 5:");
        service.findEmployeeById(employees, 5)
                .ifPresent(System.out::println);
    }
}
