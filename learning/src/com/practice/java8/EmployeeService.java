package com.practice.java8;

import java.time.LocalDate;
import java.time.Period;
import java.util.*;
import java.util.stream.Collectors;

public class EmployeeService {

    // Filtering
    public List<Employee> getEmployeesWithSalaryGreaterThan(List<Employee> employees, double salary) {
        return employees.stream()
                .filter(e -> e.getSalary() > salary)
                .collect(Collectors.toList());
    }

    public List<Employee> getEmployeesByDepartment(List<Employee> employees, String department) {
        return employees.stream()
                .filter(e -> e.getDepartment().equalsIgnoreCase(department))
                .collect(Collectors.toList());
    }

    public List<Employee> getEmployeesByAgeRange(List<Employee> employees, int minAge, int maxAge) {
        return employees.stream()
                .filter(e -> e.getAge() >= minAge && e.getAge() <= maxAge)
                .collect(Collectors.toList());
    }

    // Sorting
    public List<Employee> sortBySalary(List<Employee> employees) {
        return employees.stream()
                .sorted(Comparator.comparing(Employee::getSalary))
                .collect(Collectors.toList());
    }

    public List<Employee> sortByNameDescending(List<Employee> employees) {
        return employees.stream()
                .sorted(Comparator.comparing(Employee::getName).reversed())
                .collect(Collectors.toList());
    }

    public List<Employee> sortByJoiningDate(List<Employee> employees) {
        return employees.stream()
                .sorted(Comparator.comparing(Employee::getJoiningDate))
                .collect(Collectors.toList());
    }

    // Mapping
    public List<String> getEmployeeNames(List<Employee> employees) {
        return employees.stream()
                .map(Employee::getName)
                .collect(Collectors.toList());
    }

    public List<Employee> increaseSalaryByPercentage(List<Employee> employees, double percentage) {
        return employees.stream()
                .map(e -> new Employee(
                        e.getId(),
                        e.getName(),
                        e.getDepartment(),
                        e.getSalary() + (e.getSalary() * percentage / 100),
                        e.getAge(),
                        e.getJoiningDate()))
                .collect(Collectors.toList());
    }

    // Grouping
    public Map<String, List<Employee>> groupByDepartment(List<Employee> employees) {
        return employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment));
    }

    public Map<String, Long> countEmployeesByDepartment(List<Employee> employees) {
        return employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()));
    }

    public Map<String, Double> averageSalaryByDepartment(List<Employee> employees) {
        return employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.averagingDouble(Employee::getSalary)));
    }

    public Map<String, Optional<Employee>> highestPaidEmployeeByDepartment(List<Employee> employees) {
        return employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.maxBy(Comparator.comparing(Employee::getSalary))));
    }

    // Reduce
    public double getTotalSalaryExpense(List<Employee> employees) {
        return employees.stream()
                .map(Employee::getSalary)
                .reduce(0.0, Double::sum);
    }

    public Optional<Employee> getHighestPaidEmployee(List<Employee> employees) {
        return employees.stream()
                .max(Comparator.comparing(Employee::getSalary));
    }

    // Optional
    public Optional<Employee> findEmployeeById(List<Employee> employees, int id) {
        return employees.stream()
                .filter(e -> e.getId() == id)
                .findFirst();
    }

    // Date
    public List<Employee> joinedBeforeYear(List<Employee> employees, int year) {
        return employees.stream()
                .filter(e -> e.getJoiningDate().getYear() < year)
                .collect(Collectors.toList());
    }

    public List<Employee> completedYearsInCompany(List<Employee> employees, int years) {
        return employees.stream()
                .filter(e -> Period.between(e.getJoiningDate(), LocalDate.now()).getYears() >= years)
                .collect(Collectors.toList());
    }
}
