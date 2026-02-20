package com.practice.java8;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDataGenerator {

    public static List<Employee> getEmployees() {

        List<Employee> employees = new ArrayList<>();

        employees.add(new Employee(1, "Amit", "IT", 90000, 30, LocalDate.of(2018, 3, 12)));
        employees.add(new Employee(2, "Rahul", "HR", 50000, 28, LocalDate.of(2020, 7, 10)));
        employees.add(new Employee(3, "Priya", "Sales", 75000, 26, LocalDate.of(2019, 1, 5)));
        employees.add(new Employee(4, "Neha", "Finance", 65000, 35, LocalDate.of(2016, 9, 23)));
        employees.add(new Employee(5, "Vikram", "IT", 120000, 40, LocalDate.of(2015, 5, 15)));
        employees.add(new Employee(6, "Sneha", "HR", 45000, 24, LocalDate.of(2022, 11, 1)));
        employees.add(new Employee(7, "Rohit", "Sales", 80000, 29, LocalDate.of(2017, 6, 18)));
        employees.add(new Employee(8, "Anjali", "Finance", 70000, 32, LocalDate.of(2018, 12, 9)));
        employees.add(new Employee(9, "Karan", "IT", 95000, 27, LocalDate.of(2021, 4, 3)));
        employees.add(new Employee(10, "Pooja", "HR", 60000, 31, LocalDate.of(2019, 8, 20)));
        employees.add(new Employee(11, "Manish", "Sales", 55000, 33, LocalDate.of(2014, 2, 14)));
        employees.add(new Employee(12, "Riya", "Finance", 85000, 29, LocalDate.of(2020, 10, 30)));
        employees.add(new Employee(13, "Arjun", "IT", 110000, 38, LocalDate.of(2013, 7, 11)));
        employees.add(new Employee(14, "Meera", "HR", 48000, 23, LocalDate.of(2023, 3, 5)));
        employees.add(new Employee(15, "Sahil", "Sales", 90000, 34, LocalDate.of(2016, 1, 25)));
        employees.add(new Employee(16, "Divya", "Finance", 72000, 28, LocalDate.of(2017, 9, 17)));
        employees.add(new Employee(17, "Varun", "IT", 130000, 42, LocalDate.of(2012, 6, 6)));
        employees.add(new Employee(18, "Kriti", "HR", 52000, 27, LocalDate.of(2021, 12, 19)));
        employees.add(new Employee(19, "Nikhil", "Sales", 78000, 30, LocalDate.of(2018, 4, 28)));
        employees.add(new Employee(20, "Isha", "Finance", 68000, 26, LocalDate.of(2022, 2, 8)));

        return employees;
    }
}
