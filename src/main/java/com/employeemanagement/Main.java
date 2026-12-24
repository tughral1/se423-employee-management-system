package com.employeemanagement;

import java.util.List;

/** Small demo that prints a salary summary for sample employees. */
public class Main {

    public static void main(String[] args) {
        List<Employee> employees = List.of(
                new Employee("Ayesha", 80_000),
                new Employee("Bilal", 100_000),
                new Employee("Sana", 150_000));

        System.out.printf("%-10s %15s %15s %15s%n", "Name", "Monthly (Rs.)", "Annual (Rs.)", "Bonus (Rs.)");
        for (Employee employee : employees) {
            System.out.printf("%-10s %,15.2f %,15.2f %,15.2f%n",
                    employee.getName(),
                    employee.getMonthlySalary(),
                    employee.calculateAnnualSalary(),
                    employee.calculateBonus());
        }
    }
}
