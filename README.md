# Employee Management System

[![Java CI with Maven](https://github.com/tughral1/se423-employee-management-system/actions/workflows/maven-ci.yml/badge.svg?branch=main)](https://github.com/tughral1/se423-employee-management-system/actions/workflows/maven-ci.yml)

SE423 Lab Task 11: a small Java application built with Maven, tested with JUnit 5, and checked by GitHub Actions.

## Rules

| Calculation | Rule |
|---|---|
| Annual salary | monthly salary x 12 |
| Bonus, salary below Rs. 100,000 | 10% of monthly salary |
| Bonus, salary Rs. 100,000 or more | 15% of monthly salary |
| Invalid salary (zero, negative, not a number) | `IllegalArgumentException` |

The brief does not say whether the bonus is on the monthly or annual salary. This project uses the monthly salary.

## Run it (JDK 21 and Maven)

```
mvn clean
mvn compile
mvn test
mvn package
java -jar target/employee-management-system-1.0.0.jar
```

## CI pipeline

`.github/workflows/maven-ci.yml` compiles, tests and packages the project on every push, and on every pull request to `main`. A failing test fails the pipeline.
