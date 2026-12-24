package com.employeemanagement;

/** An employee record with annual salary and bonus calculations. */
public class Employee {

    private static final int MONTHS_PER_YEAR = 12;
    private static final double HIGH_SALARY_THRESHOLD = 100_000;
    private static final double STANDARD_BONUS_RATE = 0.10;
    private static final double HIGH_SALARY_BONUS_RATE = 0.15;

    private final String name;
    private final double monthlySalary;

    /**
     * @throws IllegalArgumentException if the name is blank, or the salary is
     *                                  not a positive, finite number
     */
    public Employee(String name, double monthlySalary) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Employee name is required");
        }
        if (!Double.isFinite(monthlySalary) || monthlySalary <= 0) {
            throw new IllegalArgumentException("Monthly salary must be greater than 0");
        }
        this.name = name;
        this.monthlySalary = monthlySalary;
    }

    public String getName() {
        return name;
    }

    public double getMonthlySalary() {
        return monthlySalary;
    }

    public double calculateAnnualSalary() {
        return monthlySalary * MONTHS_PER_YEAR;
    }

    /** Bonus on the monthly salary: 10% below Rs. 100,000, otherwise 15%. */
    public double calculateBonus() {
        double rate = monthlySalary < HIGH_SALARY_THRESHOLD
                ? STANDARD_BONUS_RATE
                : HIGH_SALARY_BONUS_RATE;
        return monthlySalary * rate;
    }
}
