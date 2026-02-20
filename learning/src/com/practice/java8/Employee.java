package com.practice.java8;

import java.time.LocalDate;
import java.util.Objects;

public class Employee {

    private final int id;
    private final String name;
    private final String department;
    private final double salary;
    private final int age;
    private final LocalDate joiningDate;

    public Employee(int id, String name, String department,
                    double salary, int age, LocalDate joiningDate) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
        this.age = age;
        this.joiningDate = joiningDate;
    }

    public int getId() { return id; }

    public String getName() { return name; }

    public String getDepartment() { return department; }

    public double getSalary() { return salary; }

    public int getAge() { return age; }

    public LocalDate getJoiningDate() { return joiningDate; }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", department='" + department + '\'' +
                ", salary=" + salary +
                ", age=" + age +
                ", joiningDate=" + joiningDate +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Employee)) return false;
        Employee employee = (Employee) o;
        return id == employee.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
