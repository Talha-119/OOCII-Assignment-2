package com.codurance.ocp;

public class Employee {

    private final int salary;
    private final int bonus;
    private final PayCalculator payCalculator;

    Employee(int salary, int bonus, EmployeeType type) {
        this(salary, bonus, type.payCalculator());
    }

    Employee(int salary, int bonus, PayCalculator payCalculator) {
        this.salary = salary;
        this.bonus = bonus;
        this.payCalculator = payCalculator;
    }

    public int payAmount() {
        return payCalculator.payAmount(salary, bonus);
    }

}