package com.codurance.srp;

public class AccountService {

    private final TransactionRecorder transactionRecorder;
    private final StatementPrinter statementPrinter;

    public AccountService(TransactionRepository transactionRepository, Clock clock, Console console) {
        this.transactionRecorder = new TransactionRecorder(transactionRepository, clock);
        this.statementPrinter = new StatementPrinter(transactionRepository, console, new StatementFormatter());
    }

    public void deposit(int amount) {
        transactionRecorder.record(amount);
    }

    public void withdraw(int amount) {
        transactionRecorder.record(-amount);
    }

    public void printStatement() {
        statementPrinter.print();
    }
}
