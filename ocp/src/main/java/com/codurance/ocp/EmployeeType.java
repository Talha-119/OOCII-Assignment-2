package com.codurance.ocp;

public enum EmployeeType {
    MANAGER((salary, bonus) -> salary + bonus),
    ENGINEER((salary, bonus) -> salary);

    private final PayCalculator payCalculator;

    EmployeeType(PayCalculator payCalculator) {
        this.payCalculator = payCalculator;
    }

    PayCalculator payCalculator() {
        return payCalculator;
    }
}
