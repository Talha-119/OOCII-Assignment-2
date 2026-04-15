package com.codurance.srp;

import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import static java.util.stream.Collectors.toCollection;

class StatementPrinter {

    private static final String STATEMENT_HEADER = "DATE | AMOUNT | BALANCE";

    private final TransactionRepository transactionRepository;
    private final Console console;
    private final StatementFormatter statementFormatter;

    StatementPrinter(
        TransactionRepository transactionRepository,
        Console console,
        StatementFormatter statementFormatter
    ) {
        this.transactionRepository = transactionRepository;
        this.console = console;
        this.statementFormatter = statementFormatter;
    }

    void print() {
        console.printLine(STATEMENT_HEADER);
        printTransactions();
    }

    private void printTransactions() {
        List<Transaction> transactions = transactionRepository.all();
        AtomicInteger balance = new AtomicInteger(0);

        transactions.stream()
            .map(transaction -> statementFormatter.format(transaction, balance.addAndGet(transaction.amount())))
            .collect(toCollection(LinkedList::new))
            .descendingIterator()
            .forEachRemaining(console::printLine);
    }
}
