package com.employeemanagement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

class EmployeeTest {

    private static final double MONEY = 0.001; // tolerance for comparing doubles

    @Test
    @DisplayName("Employee keeps its name and monthly salary")
    void storesDetails() {
        Employee employee = new Employee("Ayesha", 80_000);

        assertEquals("Ayesha", employee.getName());
        assertEquals(80_000, employee.getMonthlySalary(), MONEY);
    }

    @Test
    @DisplayName("Annual salary is 12 x monthly salary")
    void calculatesAnnualSalary() {
        assertEquals(600_000, new Employee("Ayesha", 50_000).calculateAnnualSalary(), MONEY);
    }

    @ParameterizedTest(name = "Rs. {0} -> bonus Rs. {1}")
    @CsvSource({"50000, 5000", "80000, 8000", "99999, 9999.9"})
    @DisplayName("10% bonus below Rs. 100,000")
    void standardBonus(double salary, double expectedBonus) {
        assertEquals(expectedBonus, new Employee("Ayesha", salary).calculateBonus(), MONEY);
    }

    @ParameterizedTest(name = "Rs. {0} -> bonus Rs. {1}")
    @CsvSource({"100000, 15000", "100001, 15000.15", "150000, 22500"})
    @DisplayName("15% bonus at Rs. 100,000 or more")
    void highSalaryBonus(double salary, double expectedBonus) {
        assertEquals(expectedBonus, new Employee("Sana", salary).calculateBonus(), MONEY);
    }

    @ParameterizedTest(name = "salary {0} is rejected")
    @ValueSource(doubles = {0, -1, -50_000, Double.NaN, Double.POSITIVE_INFINITY})
    @DisplayName("Invalid salaries are rejected")
    void rejectsInvalidSalary(double salary) {
        assertThrows(IllegalArgumentException.class, () -> new Employee("Ayesha", salary));
    }

    @ParameterizedTest(name = "name \"{0}\" is rejected")
    @NullAndEmptySource
    @ValueSource(strings = "   ")
    @DisplayName("Missing names are rejected")
    void rejectsMissingName(String name) {
        assertThrows(IllegalArgumentException.class, () -> new Employee(name, 50_000));
    }
}
